import dao.DonorDao;
import model.Donor;
public class Main
{
    public static void main(String[] args)
    {
        DonorDao dao = new DonorDao();
        dao.addDonor(new Donor("Egor", "egor@mail.com"));
        dao.showDonors();
    }
}
