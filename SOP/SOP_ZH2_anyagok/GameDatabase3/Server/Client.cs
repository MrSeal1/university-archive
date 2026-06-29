using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Net.Sockets;
using System.Runtime.Remoting.Metadata.W3cXsd2001;
using System.Text;
using System.Threading;
using System.Threading.Tasks;

namespace Server
{
    internal class Client
    {
        public static List<Client> clients = new List<Client>();
        public static void KillAllClient()
        {
            foreach (Client client in clients)
            {
                client.Close();
            }
        }

        StreamReader reader;
        StreamWriter writer;
        TcpClient client;
        Player currentPlayer = null;
        Thread clientFetch;

        public Client(TcpClient client)
        {
            this.client = client;
            reader = new StreamReader(client.GetStream());
            writer = new StreamWriter(client.GetStream());

            clients.Add(this);

            clientFetch = new Thread(FetchCommands);
            clientFetch.Start();

            Console.WriteLine("New client connected.");
        }

        void FetchCommands()
        {
            try
            {
                while (true)
                {
                    string command = reader.ReadLine();
                    Console.WriteLine($"Recieved command: {command}");
                    ProcessCommand(command);
                }
            }
            catch (Exception)
            {
            }
            finally
            {
                Close();
                Console.WriteLine("Error while listening to client...");
            }
        }

        void ProcessCommand(string command)
        {
            string[] processedData = command.Split(' ');
            processedData[0] = processedData[0].ToLower();
            switch (processedData[0])
            {
                case "exit":
                    SendInfoToClient("Goodbye!");
                    Close();
                    break;
                case "login":
                    Login(processedData);
                    break;
                case "logout":
                    Logout();
                    break;
                case "register":
                    Register(processedData);
                    break;
                case "list":
                    if (processedData.Length == 2) 
                    {
                        List(processedData); break; 
                    }
                    List();
                    break;
                case "add":
                    AddGame(processedData);
                    break;
                case "lookup":
                    Lookup(processedData);
                    break;
                case "favorite":
                    Favorite(processedData);
                    break;
                default:
                    SendInfoToClient($"Invalid command: {command}");
                    break;
            }
        }
        // favorite 2
        void Favorite(string[] data)
        {
            if (currentPlayer == null)
            {
                SendInfoToClient("You are not logged in.");
                return;
            }
            if (data.Length != 2)
            {
                SendInfoToClient("Invalid parameter count.");
                return;
            }
            int fav;
            if (!int.TryParse(data[1], out fav))
            {
                SendInfoToClient("Not integer value.");
                return;
            }
            Player.players.Find(p => p.Username == currentPlayer.Username).Favorite = fav;
            //foreach (var player in Player.players)
            //{
            //    if (player.Username == currentPlayer.Username) player.Favorite = fav;
            //}
        }
        // lookup player herbak
        void Lookup(string[] data)
        {
            if (currentPlayer == null)
            {
                SendInfoToClient("You are not logged in.");
                return;
            }
            if (data.Length != 3)
            {
                SendInfoToClient("Invalid parameter count.");
                return;
            }

            switch (data[1])
            {
                case "player":
                    List<Player> lookupPlayers = new List<Player>();
                    lookupPlayers = Player.players.FindAll(p => p.Username.Contains(data[2]));
                    if (lookupPlayers.Count == 0)
                    {
                        SendInfoToClient("Player is not avaiable with this name!");
                        return;
                    }
                    foreach (var player in lookupPlayers)
                    {
                        SendInfoToClient($"Name: {player.Username}, Favorite: {player.Favorite}");
                    }
                    break;
                case "game":
                    List<Game> lookupGames = new List<Game>();
                    lookupGames = Game.games.FindAll(g => g.Name.Contains(data[2]));
                    if (lookupGames.Count == 0)
                    {
                        SendInfoToClient("Game is not avaiable with this name!");
                        return;
                    }
                    foreach (var game in lookupGames)
                    {
                        SendInfoToClient($"Name: {game.Name}, PEGI: {game.Pegi}");
                    }
                    break;
                default:
                    SendInfoToClient("Invalid parameter.");
                    return;
            }
        }

        // add LOL 12
        // add CSGO
        void AddGame(string[] data)
        {
            if (currentPlayer == null)
            {
                SendInfoToClient("You are not logged in.");
                return;
            }
            if (data.Length != 3 && data.Length != 2)
            {
                SendInfoToClient("Invalid parameter count.");
                return;
            }
            if (data.Length == 3)
            {
                int num;
                if (!int.TryParse(data[2], out num))
                {
                    SendInfoToClient("Not integer value.");
                    return;
                }

                Game.games.Add(new Game(data[1], num));
                SendInfoToClient($"Resource added.");
                return;
            }
            Game.games.Add(new Game(data[1], 0));
            SendInfoToClient($"Resource added.");
        }

        void List()
        {
            if (currentPlayer == null)
            {
                SendInfoToClient("You are not logged in.");
                return;
            }
            foreach (Game g in Game.games)
            {
                SendInfoToClient($"ID: {g.Id}, Name: {g.Name}, PEGI: {g.Pegi}");
            }
        }
        // list 16
        void List(string[] data)
        {
            int listPegi;
            if (!int.TryParse(data[1], out listPegi))
            {
                SendInfoToClient("Pegi must be an integer!");
                return;
            }
            if (currentPlayer == null)
            {
                SendInfoToClient("You are not logged in.");
                return;
            }
            foreach (Game g in Game.games.FindAll(g => g.Pegi == listPegi))
            {
                SendInfoToClient($"ID: {g.Id}, Name: {g.Name}");
            }
        }


        void Register(string[] data) // data == { register, herbakmarcell, user@gmail.com, pass } - true
        {
            if (data.Length != 4) 
            {
                SendInfoToClient("Invalid parameter count.");
                return;
            }
            if (currentPlayer != null)
            {
                SendInfoToClient("You are already logged in.");
                return;
            }

            if (Player.TryRegister(data[1], data[2], data[3]))
            {
                SendInfoToClient($"Registration successful for {data[1]}."); // herbakmarcell
                string[] loginData = { data[0], data[1], data[3] }; // data - 4 elemű viszont a login 3-at vár
                // register, herbakmarcell, pass
                Login(loginData);
            }
            else
            {
                SendInfoToClient("Username or email already taken.");
            }

        }

        void Logout()
        {
            if (currentPlayer != null)
            {
                currentPlayer = null;
                SendInfoToClient("You are logged out.");
            }
            else
            {
                SendInfoToClient("You are not logged in.");
            }

        }

        void Login(string[] data)
        {
            if (data.Length != 3)
            {
                SendInfoToClient("Invalid parameter count.");
                return;
            }
            if (currentPlayer != null)
            {
                SendInfoToClient("You are already logged in.");
                return;
            }
            currentPlayer = Player.TryLogin(data[1], data[2]);
            if (currentPlayer == null)
            {
                SendInfoToClient("Invalid username or password.");
                return;
            }
            else
            {
                SendInfoToClient($"User {currentPlayer.Username} logged in.");
            }

        }

        void SendInfoToClient(string msg)
        {
            writer.WriteLine(msg);
            writer.Flush();
        }

        public void Close()
        {
            reader.Close();
            writer.Close();
            client.Close();
            clients.Remove(this);
        }
    }
}
