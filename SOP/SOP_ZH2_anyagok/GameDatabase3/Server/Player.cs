using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Net;
using System.Resources;
using System.Text;
using System.Threading.Tasks;
using System.Xml.Linq;

namespace Server
{
    internal class Player
    {

        public static List<Player> players = new List<Player>();
        private string username;

        public string Username
        {
            get { return username; }
            set { username = value; }
        }

        private string email;

        public string Email
        {
            get { return email; }
            set { email = value; }
        }

        private string password;

        public string Password
        {
            get { return password; }
            set { password = value; }
        }

        private int favorite;

        public int Favorite
        {
            get { return favorite; }
            set { favorite = value; }
        }

        public Player(string username, string email, string password, int favorite)
        {
            this.username = username;
            this.email = email;
            this.password = password;
            this.favorite = favorite;
        }

        public static Player TryLogin(string emailOrUsername, string password)
        {
            return players.Find(u => (u.Username == emailOrUsername || u.Email == emailOrUsername) && u.Password == password);
        }

        public static bool TryRegister(string username, string email, string password)
        {
            if (players.Find(u => u.Username == username) != null && players.Find(u => u.Email == email) != null)
            {
                return false;
            }

            players.Add(new Player(username, email, password, -1));
            return true;
        }


        public static void LoadPlayers(string fileName)
        {
            players.Clear();
            if (File.Exists(fileName))
            {
                XDocument xml = XDocument.Load(fileName);
                foreach (var user in xml.Descendants("player"))
                {
                    Player p = new Player((string)user.Attribute("username"), (string)user.Attribute("email"), (string)user.Attribute("password"), (int)user.Attribute("favorite"));
                    players.Add(p);
                }
            }
        }

        public static void SavePlayers(string fileName)
        {
            XElement root = new XElement("players");
            foreach (Player p in players)
            {
                root.Add(new XElement("player",
                    new XAttribute((XName)"username", p.Username),
                    new XAttribute((XName)"email", p.Email),
                    new XAttribute((XName)"password", p.Password),
                    new XAttribute((XName)"favorite", p.Favorite)
                    ));
            }
            XDocument xml = new XDocument(root);
            xml.Save(fileName);
        }

    }
}
