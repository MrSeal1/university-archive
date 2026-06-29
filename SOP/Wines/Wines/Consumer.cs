using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace Wines
{
    internal class Consumer
    {
        static uint ID;
        uint id;
        int packCount;
        WineType packType;

        public uint Id { get => id; set => id = value; }
        internal WineType PackType { get => packType; set => packType = value; }

        public Consumer(WineType packType)
        {
            id = ID++;
            this.packType = packType;
        }

        public void Work()
        {
            Product product = null;
            packCount = 0;
            while (Controller.products.Count > 0 || Controller.areProducersWorking)
            {
                if (Controller.TryConsume(this, out product))
                {
                    Console.WriteLine($"{this} has consumed {product}.");
                    packCount++;
                }
                if (packCount == 2)
                {
                    Console.WriteLine($"{this} has packed the wines.");
                    packCount = 0;
                }
                product = null;
            }
            Console.WriteLine($"{this} has stopped working.");
        }

        public override string ToString()
        {
            return $"Consumer: {id}";
        }
    }
}
