namespace ConsoleApp1
{
    public class Ajto : IPortaSzolgaltatas
    {
        private Random _rnd = new Random();

        // 95% eséllyel sikerül
        public void Nyit()
        {
            if(_rnd.Next(100) < 95)
            {
                Console.WriteLine("Az ajtó kinyílt.");
            }
            else
            {
                throw new JamException();
            }
        }

        // 95% eséllyel sikerül
        public void Zar()
        {
            if (_rnd.Next(100) < 95)
            {
                Console.WriteLine("Az ajtó bezárult.");
            }
            else
            {
                throw new JamException();
            }
        }
    }
}
