using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Xml.Linq;

namespace Server
{
    internal class Game
    {
        int id;
        string name;
        int pegi;

        public static List<Game> games = new List<Game>();

        public Game(string name, int pegi)
        {
            this.id = 0;
            this.name = name;
            this.pegi = pegi;
        }

        public string Name { get => name; set => name = value; }
        public int Pegi { get => pegi; set => this.pegi = value; }
        public int Id { get => id; set => this.id = value; }

        public static void LoadGames(string fileName)
        {
            games.Clear();
            if (File.Exists(fileName))
            {
                XDocument xml = XDocument.Load(fileName);
                foreach (var game in xml.Descendants("game"))
                {
                    Game g = new Game((string)game.Attribute("name"), (int)game.Attribute("pegi"));
                    games.Add(g);
                }
            }
        }

        public static void SaveGames(string fileName)
        {
            XElement root = new XElement("games");
            foreach (Game g in games)
            {
                root.Add(new XElement("game",
                    new XAttribute((XName)"id", g.Id),
                    new XAttribute((XName)"name", g.Name),
                    new XAttribute((XName)"pegi", g.Pegi)
                    ));
            }
            XDocument xml = new XDocument(root);
            xml.Save(fileName);
        }
    }
}
