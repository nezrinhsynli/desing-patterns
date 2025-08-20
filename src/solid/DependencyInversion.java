package solid;

public class DependencyInversion {
}

//Bad example
class MySqlDB{
    public void connect(){
        System.out.println("Connecting to DB");
    }
}

class UserService{
    MySqlDB mySqlDB = new MySqlDB();

    public void loadUser(){
        mySqlDB.connect();
    }
}


//Good example
interface DataBase{
    void connect();
}

class MySqlDB1 implements DataBase{

    @Override
    public void connect() {
        System.out.println("Connecting MySQL DB");
    }
}


class PostgresSQLDataBase implements DataBase{

    @Override
    public void connect() {
        System.out.println("Connecting to PostgresSQL DB");
    }
}

class UserService1{
    private final DataBase dataBase;

    UserService1(DataBase dataBase) {
        this.dataBase = dataBase;
    }

    public void loadUser(){
        dataBase.connect();
    }
}

