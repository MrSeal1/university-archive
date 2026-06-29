namespace ConsoleApp1
{
    public class Portas
    {
        private IPortaSzolgaltatas _ajto;

        public Portas(IPortaSzolgaltatas ajto)
        {
            _ajto = ajto;
        }

        public void VendegErkezik()
        {
            try
            {
                Console.WriteLine("Vendég érkezik, nyitom az ajtót");
                _ajto.Nyit();
            }
            catch (JamException)
            {
                Console.WriteLine("Hiba: Beragadt az ajtó.");
            }
            catch (Exception ex)
            {
                Console.WriteLine("Váratlan hiba: " + ex.Message);
            }
        }
    }
}
