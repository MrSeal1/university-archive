using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace Wines
{
    internal class Controller
    {
        static List<Producer> producers = new List<Producer>();
        static List<Consumer> consumers = new List<Consumer>();
        public static List<Product> products = new List<Product>();
        public static bool areProducersWorking = false;
        static int maxProductCount = 30;

        public static bool TryProduce(Producer producer, Product product, Mode mode)
        {
            bool success = false;

            Monitor.Enter(products);
            switch (mode)
            {
                case Mode.CREATE:
                    while (products.Count == maxProductCount)
                    {
                        Console.WriteLine($"{producer} is waiting...");
                        Monitor.Wait(products);
                    }
                    if (products.Count < maxProductCount)
                    {
                        products.Add(product);
                        success = true;
                    }
                    break;
                case Mode.FILL:
                    product.Volume = 5;
                    break;
            }
            
            Monitor.PulseAll(products);
            Monitor.Exit(products);

            return success;
        }

        public static bool TryConsume(Consumer consumer, out Product product)
        {
            bool success = false;
            product = null;
            if (!areProducersWorking)
                return success;
            Monitor.Enter(products);            
            while ((products.Count == 0 && areProducersWorking) || (products.Count > 0 && areProducersWorking && products.Count(x=> x.WineType == consumer.PackType && x.Volume == 5) == 0))
            {
                Console.WriteLine($"{consumer} is waiting...");
                Monitor.Wait(products);
            }
            
            if (products.Count > 0)
            {
                product = products.First(x => x.WineType == consumer.PackType);
                
                if(product.Volume == 5)
                {
                    products.Remove(product);
                    success = true;
                }
                
            }
            switch (consumer.PackType)
            {
                case WineType.WHITE:
                    consumer.PackType = WineType.RED;
                    break;
                case WineType.RED:
                    consumer.PackType = WineType.WHITE;
                    break;
            }
            Monitor.PulseAll(products);
            Monitor.Exit(products);

            return success;
        }

        public static void CheckProducerWorkingState()
        {
            foreach (Producer producer in producers)
            {
                if (producer.IsWorking)
                {
                    return;
                }
            }
            areProducersWorking = false;
        }

        public static void CreateConsumers()
        {
            consumers.Add(new Consumer(WineType.WHITE));
            consumers.Add(new Consumer(WineType.RED));
        }

        public static void CreateProducers(int amountToProduce, WineType produceType, int amount)
        {
            for (int i = 0; i < amount; i++)
            {
                producers.Add(new Producer(amountToProduce, produceType));
            }
        }

        public static void StartThreads()
        {
            areProducersWorking = true;
            foreach (var producer in producers)
            {
                new Thread(producer.Work).Start();
            }
            foreach (var consumer in consumers)
            {
                new Thread(consumer.Work).Start();
            }
        }
    }
}
