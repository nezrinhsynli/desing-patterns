package solid;

public class SingleResponsibility {
}

//Bad example
class Invoice{

    public void calculateTotal(){
        //calculate
    }

    public void saveDB(){
        //save db
    }
}


//Good example
class InvoiceRepository{

    public void saveDB(){
        //save db
    }
}

