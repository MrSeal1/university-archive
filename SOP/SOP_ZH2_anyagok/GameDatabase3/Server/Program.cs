using System;
using System.Collections.Generic;
using System.Configuration;
using System.Linq;
using System.Net;
using System.Net.Sockets;
using System.Text;
using System.Threading;
using System.Threading.Tasks;

namespace Server
{
    internal class Program
    {
        static bool listen = true;
        static TcpListener server;

        private const string gameFile = "games.xml";
        private const string playerFile = "players.xml";

        static void Main(string[] args)
        {
            Player.LoadPlayers(playerFile);
            Game.LoadGames(gameFile);

            IPAddress ip = IPAddress.Parse(ConfigurationManager.AppSettings["ip"].ToString());
            int port = int.Parse(ConfigurationManager.AppSettings["port"].ToString());

            server = new TcpListener(ip, port);
            server.Start();

            new Thread(WaitForClient).Start();

            Console.WriteLine("Press Enter to shutdown the server.");
            Console.ReadLine();

            listen = false;
            Client.KillAllClient();
            server.Stop();
            Player.SavePlayers(playerFile);
            Game.SaveGames(gameFile);
        }

        static void WaitForClient()
        {
            while (listen)
            {
                if (server.Pending())
                {
                    TcpClient client = server.AcceptTcpClient();
                    new Client(client);
                }
            }
        }
    }
}
