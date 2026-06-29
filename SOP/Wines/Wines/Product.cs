using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace Wines
{
    internal class Product
    {
        static uint ID;
        uint id;
        int volume;
        public int Volume { get => volume; set => volume = value; }
        WineType wineType;
        internal WineType WineType { get => wineType; set => wineType = value; }

        public Product(WineType wineType, int volume)
        {
            id = ID++;
            this.wineType = wineType;
            this.volume = volume;
        }

        public override string ToString()
        {
            return $"Product {id}; Type: {wineType}; Volume: {volume}";
        }
    }
}
