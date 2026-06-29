using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace Wines
{
    internal class Producer
    {
        static uint ID;
        uint id;
        int amountToProduce;
        int productCount;
        WineType produceType;
        bool isWorking;
        public bool IsWorking { get => isWorking; set => isWorking = value; }

        Mode mode;
        public Mode Mode { get => mode; set => mode = value; }

        Random rnd = new Random();

        public Producer(int amountToProduce, WineType produceType)
        {
            id = ID++;
            this.amountToProduce = amountToProduce;
            this.produceType = produceType;
            this.mode = Mode.CREATE;
            isWorking = false;
            
        }

        public void Work()
        {
            productCount = 0;
            isWorking = true;
            Product product = null;
            int index = 0;
            while (productCount < amountToProduce || Controller.products.Count != 0 && index < Controller.products.Count)
            {
                if(productCount == amountToProduce)
                    this.mode = Mode.FILL;
                switch (mode)
                {
                    case Mode.CREATE:
                        if (product == null)
                        {
                            int productVolume = /* rnd.Next(1, 6);*/ 5;
                            product = new Product(produceType, productVolume);
                        }
                        if (Controller.TryProduce(this, product, mode))
                        {
                            productCount++;
                            Console.WriteLine($"{this} has produced {product}.");
                        }
                        Thread.Sleep(1000);
                        break;
                    case Mode.FILL:
                            product = Controller.products[index];
                            if (product.WineType == produceType)
                            {
                                Controller.TryProduce(this, product, mode);
                                Console.WriteLine($"{this} has filled {product}.");
                            }
                        index++;
                        Thread.Sleep(1000);
                        break;
                }
                product = null;
            }
            
            isWorking = false;
            Controller.CheckProducerWorkingState();
            Console.WriteLine($"{this} has stopped working.");
        }
        public override string ToString()
        {
            return $"Producer {id}";
        }
    }
}
