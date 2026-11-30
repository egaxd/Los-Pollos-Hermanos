package cli.managers;

import java.util.List;
import model.location.Address;
import model.store.Product;
import model.store.Warehouse;
import util.Print;
import util.Reader;

public class StoresManager {

    private static void header(String title) {
        System.out.print("\n\t" + title + "\n");
        System.out.print("\t------------------------------------------\n");
    }

    public static Reader scan = new Reader();

    public static void showWarehouses(List <Warehouse> almacenes) {
        header("SHOW WAREHOUSES");
        if(almacenes.stream().noneMatch(Warehouse::isActive)){
            System.out.print("\tNo hay ningún almacén registrado actualmente\n");
            return;
        }
        
        System.out.println();
        for(Warehouse warehouse : almacenes) {
            if (!warehouse.isActive()) continue;
            warehouse.showWarehouse();
            System.out.print("\t-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-\n\n\n");
        }
    }

    private static Warehouse findWarehouse(List<Warehouse> warehouses, String id) {
        if (id == null) {
            return null;
        }
        for(Warehouse warehouse: warehouses) {
            if(warehouse.isActive() && warehouse.getId().equalsIgnoreCase(id.trim()))
                return warehouse;
        }
        return null;
    }

    public static void selectionOfWarehouse(List <Warehouse> almacenes) {
        header("SELECT WAREHOUSE");
        if(almacenes.stream().noneMatch(Warehouse::isActive)){
            System.out.print("\tError: Cree un almacén para poder seleccionarlo\n");
            return;
        }

        String id;
        int op;
        Warehouse almacen;
        do{
            System.out.print("\tIngrese el ID del almacén: ");
            id = scan.readString();
            almacen = findWarehouse(almacenes, id);

            if(almacen == null) {
                System.out.print("\tNo existe ningún almacén con ese ID\n");
            } else {
                boolean repeat = true;

                do{
                    System.out.print("\n\t"+almacen.getId()+"\n");
                    Print.warehouseOptions();
                    op = scan.readInt();
                    while (op < 1 || 6 < op) {
                        System.out.print("\tPor favor, seleccione una opción válida: ");
                        op = scan.readInt();
                    } 
                    
                    switch(op) {
                        case 1 -> {
                            almacen.showProducts();
                        }
                        case 2 -> {
                            if(almacen.isEmpty()) {
                                System.out.print("\tAlmacén vacío: Agregue productos para poder buscarlos\n");
                                break;
                            }

                            boolean again = true;
                            while(again){
                                String productoID;
                                Product producto;

                                System.out.print("\n\tBUSCAR UN PRODUCTO\n");
                                System.out.print("\t----------------------------------------\n");
                                System.out.print("\tIngrese el ID del elemento a buscar: ");
                                productoID = scan.readString();
                                producto = almacen.findProduct(productoID);
                                if(producto != null) {
                                    System.out.println(producto);
                                } else {
                                    System.out.print("\tNo existe un producto con ese ID\n");
                                }
                                System.out.print("\n\t¿Desea ingresar otro ID? (Y/N): ");
                                if(!scan.confirmationReader())
                                    again = false;
                            }
                        }
                        case 3 -> {
                            do{
                                int addOp;
                                System.out.print("\n\tAGREGAR UN PRODUCTO\n");
                                System.out.print("\t----------------------------------------\n");
                                System.out.print("\t1. Agregar a un producto\n");
                                System.out.print("\t2. Ingresar un nuevo producto\n");
                                System.out.print("\tSeleccione una opción: ");
                                addOp = scan.readInt();
                                while(addOp < 1 || addOp > 2) {
                                    System.out.print("\tPor favor, seleccione una opción válida: ");
                                    addOp = scan.readInt();
                                }
                                switch(addOp) {
                                    case 1 -> {
                                        if(almacen.isEmpty()) {
                                            System.out.print("\tAlmacén vacío, no es posible agregar a un producto\n");
                                            break;
                                        }
                                        String productoID;
                                        Product producto;

                                        System.out.print("\tIngrese el ID del producto: ");
                                        productoID = scan.readString();
                                        producto = almacen.findProduct(productoID);
                                        if(producto != null) {
                                            int amount;
                                            System.out.print(producto);
                                            System.out.print("\n\tIngrese la cantidad de producto a agregar: ");
                                            amount = scan.readInt(true);
                                            almacen.addProduct(productoID, amount);
                                            System.out.print("\tProducto agregado\n");
                                        } else {
                                            System.out.print("\tNo existe un producto con ese ID\n");
                                        }
                                    }
                                    case 2 -> {
                                        String name;
                                        String description;
                                        int amount;
                                        double weightPerUnit;
                                        Product product;
                                        Product existence;

                                        System.out.print("\tIngrese el nombre del producto: ");
                                        name = scan.readString();
                                        System.out.println("\tIngrese la descripción del producto: ");
                                        System.out.print("\t");
                                        description = scan.readString();
                                        System.out.print("\tEscriba la cantidad de producto: ");
                                        amount = scan.readInt(true);
                                        System.out.print("\tIngrese el peso por unidad: ");
                                        weightPerUnit = scan.readDouble(true);
                                        while (weightPerUnit <= 0) {
                                            System.out.print("\tPor favor, ingrese un valor positivo mayor a 0: ");
                                            weightPerUnit = scan.readDouble(true);
                                        }
                                        product = new Product(name, description, amount, weightPerUnit);
                                        existence = almacen.findProduct(product.getId());
                                        if(existence != null && existence.getWeightPerUnit() != product.getWeightPerUnit()) {
                                            System.out.print("\tError: Ya existe un producto con ese nombre y descripcion\n");
                                            System.out.print("\tModifique estos campos para poder agregar el producto\n");
                                            break;
                                        }
                                        almacen.addProduct(product);
                                        System.out.print("\tProducto agregado exitosamente\n");
                                    }
                                }
                                System.out.print("\n\t¿Desea agregar otro producto?(Y/N): ");
                            }while(scan.confirmationReader());
                        }
                        case 4 -> {
                            if(almacen.isEmpty()) {
                                System.out.print("\tAlmacén vacío, no es posible retirar productos\n");
                                break;
                            }

                            boolean again = false;
                            do {
                                again = false;
                                int delOp;
                                String productoID;
                                Product producto;

                                System.out.print("\n\tELIMINAR UN PRODUCTO\n");
                                System.out.print("\t----------------------------------------\n");
                                System.out.print("\tIngrese el ID del producto: ");
                                productoID = scan.readString();
                                producto = almacen.findProduct(productoID);
                                System.out.println();
                                if(producto != null){
                                    System.out.print(producto);
                                    System.out.print("\n\n\t1. Retirar de un producto\n");
                                    System.out.print("\t2. Eliminar producto\n");
                                    System.out.print("\tSeleccione una opción: ");
                                    delOp = scan.readInt();
                                    while(delOp < 1 || delOp > 2) {
                                        System.out.print("\tPor favor, seleccione una opción válida: ");
                                        delOp = scan.readInt();
                                    }
                                    if(delOp == 1) {
                                        if(producto.getAmount() > 0) {
                                            boolean tryAgain = false;
                                            do{
                                                int amount;
                                                System.out.print("\tIngrese la cantidad a retirar: ");
                                                amount = scan.readInt(true);
                                                if(almacen.removeFromProduct(productoID, amount)) {
                                                    System.out.print("\n\tProducto retirado exitosamente\n");
                                                }
                                                else {
                                                    System.out.print("\n\tLa cantidad a retirar excede la cantidad existente de producto\n");
                                                    System.out.print("\t¿Desea modificar la cantidad a retirar?(Y/N): ");
                                                    tryAgain = scan.confirmationReader();
                                                }
                                            }while(tryAgain);
                                        } else {
                                            System.out.print("\tEl producto seleccionado no cuenta con unidades para retirar\n");
                                        }
                                    } else {
                                        almacen.removeAllProduct(productoID);
                                        System.out.print("\tProducto totalmente removido\n");
                                    }
                                } else {
                                    System.out.print("\tNo existe un producto con ese ID\n");
                                }
                                if(!almacen.isEmpty()){
                                    System.out.print("\n\t¿Desea retirar otro producto?(Y/N): ");
                                    again = scan.confirmationReader();
                                }
                            }while(again);
                        }
                        case 5 -> {
                            if(almacen.isEmpty()) {
                                System.out.print("\tAlmacén vacío, no es posible modificar productos\n");
                                break;
                            }

                            String productoID;
                            Product producto;
                            do{
                                System.out.print("\n\tMODIFICAR UN PRODUCTO\n");
                                System.out.print("\t----------------------------------------\n");
                                System.out.print("\tIngrese el ID del producto a modificar: ");
                                productoID = scan.readString();
                                producto = almacen.findProduct(productoID);
                                System.out.println();
                                if(producto != null) {
                                    do{
                                        System.out.println();
                                        System.out.print(producto);
                                        int modOp;
                                        System.out.print("\n\n\t1. Modificar cantidad\n");
                                        System.out.print("\t2. Modificar peso por unidad\n");
                                        System.out.print("\tSeleccione una opción: ");
                                        modOp = scan.readInt();
                                        while(modOp < 1 || modOp > 2) {
                                            System.out.print("\tPor favor, seleccione una opción válida: \n");
                                            modOp = scan.readInt();
                                        }
                                        if(modOp == 1) {
                                            int amount;
                                            System.out.print("\tIngrese la nueva cantidad: ");
                                            amount = scan.readInt(true);
                                            producto.setAmount(amount);
                                            System.out.print("\tCantidad actualizada\n");
                                        } else {
                                            double weightPerUnit;
                                            System.out.print("\tIngrese el nuevo peso: ");
                                            weightPerUnit = scan.readDouble(true);
                                            while (weightPerUnit <= 0) {
                                                System.out.print("\tPor favor, ingrese un valor positivo mayor a 0: ");
                                                weightPerUnit = scan.readDouble(true);
                                            }
                                            producto.setWeightPerUnit(weightPerUnit);
                                            System.out.print("\tPeso por unidad actualizado\n");
                                        }
                                        System.out.print("\t¿Desea modificar otra característica?(Y/N): ");
                                    }while(scan.confirmationReader());
                                } else {
                                    System.out.print("\tNo existe un producto con ese ID\n");
                                }
                                System.out.print("\t¿Desea modificar otro producto?(Y/N): ");
                            }while(scan.confirmationReader());
                        }
                        case 6 -> {
                            repeat = false;
                        }
                    }
                }while(repeat);
            }
            System.out.print("\t¿Desea ingresar otro ID? (Y/N): ");  
        }while(scan.confirmationReader());
        System.out.print("\tRegresando al menu de almacenes...\n");
    }

    public static void newWarehouse(List<Warehouse> almacenes) {
        header("ADD WAREHOUSE");
        String street;
        int number;
        String suburb;
        String zipCode;
        String city;
        String phoneNumber;
        Address address;
        System.out.print("\n\tIngrese la calle donde se ubica el nuevo almacén\n");
        System.out.print("\t");
        street = scan.readString();
        System.out.print("\tIngrese el numero exterior\n");
        System.out.print("\t");
        number = scan.readInt(true);
        System.out.print("\tIngrese el suburbio donde esta ubicado\n");
        System.out.print("\t");
        suburb = scan.readString();
        System.out.print("\tIngrese código postal\n");
        System.out.print("\t");
        zipCode = scan.readString();
        System.out.print("\tIngrese la ciudad donde esta ubicado\n");
        System.out.print("\t");
        city = scan.readString();
        System.out.print("\tIngrese el numero de teléfono\n");
        System.out.print("\t");
        phoneNumber = scan.readString();
        address = new Address(street, number, suburb, zipCode, city, phoneNumber);
        almacenes.add(new Warehouse(address));
        System.out.print("\tAlmacén creado exitosamente\n");
    }

    public static void deleteWarehouse(List<Warehouse> almacenes) {
        header("DELETE WAREHOUSE");
        if(almacenes.stream().noneMatch(Warehouse::isActive)) {
            System.out.print("\tNo hay ningún almacén registrado actualmente\n");
            return;
        } 

        boolean again = false;
        do{
            again = false;
            String id;
            Warehouse warehouse;
            System.out.print("\n\tIngrese el ID del almacén a eliminar: ");
            id = scan.readString();
            warehouse = findWarehouse(almacenes, id);

            System.out.println();

            if(warehouse != null) {
                warehouse.setActive(false);
                System.out.print("\tEl almacén ha sido desactivado exitosamente\n");
            } else {
                System.out.print("\tNo hay ningún almacén registrado con ese ID\n");
            }

            if(almacenes.stream().anyMatch(Warehouse::isActive)){
                System.out.print("\t¿Desea eliminar otro almacen?(Y/N)\n");
                System.out.print("\t");
                again = scan.confirmationReader();
            } 
        }while(again && almacenes.stream().anyMatch(Warehouse::isActive));
    }

    public static void searchProduct(List<Warehouse> almacenes) {
        header("SEARCH PRODUCT");
        if(almacenes.stream().noneMatch(Warehouse::isActive)) {
            System.out.print("\tError, no hay ningún almacén registrado actualmente\n");
            return;
        } 

        String name;
        int count = 0;
        System.out.println("\n\tIngrese el nombre del elemento a buscar: ");
        System.out.print("\t");
        name = scan.readString();
        System.out.println();

        System.out.println();
        for (Warehouse warehouse : almacenes) {
            if (!warehouse.isActive()) continue;
            List<Product> coincidences = warehouse.findByName(name);
            if (!coincidences.isEmpty()) {
                System.out.print("\t" + warehouse.getId()+"\n");
                warehouse.showAddress();
                for (Product product : coincidences) {
                    count++;
                    System.out.println(product);
                }
                System.out.print("\t---------------------------------\n");
            }
        }

        if (count == 0) {
            System.out.print("\tNo se encontró ningún producto con ese nombre\n");
        }
    }
}
