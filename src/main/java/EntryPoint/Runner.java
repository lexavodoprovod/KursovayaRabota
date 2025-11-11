package EntryPoint;

import DAO.JDBC.MySQLDAOFactory;
import DAO.Interfaces.IDAOFactory;
import DAO.Interfaces.TrackDAO;
import menu.Menu;

public class Runner {
    public static void main(String[] args) {
        IDAOFactory factory = MySQLDAOFactory.getInstance();
        TrackDAO dao = factory.getTrackDAO();
        Menu.menu(dao);
    }
}
