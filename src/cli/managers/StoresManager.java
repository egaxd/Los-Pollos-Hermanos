package cli.managers;

import java.util.List;
import model.location.Address;
import model.store.Product;
import model.store.Warehouse;
import util.Print;
import util.Reader;

public class StoresManager {
    public static Reader scan = new Reader();

    public static void showWarehouses(List <Warehouse> almacenes) {
        if(almacenes.isEmpty()){
            System.out.println("\tNo hay ningun almacen registrado actualmente");
            return;
        }
        
        for(Warehouse warehouse : almacenes) {
            warehouse.showWarehouse();
            System.out.println("-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-");
        }
    }

    private static Warehouse findWarehouse(List<Warehouse> warehouses, String id) {
        if (id == null) {
            return null;
        }
        for(Warehouse warehouse: warehouses) {
            if(warehouse.getId().equalsIgnoreCase(id.trim()))
                return warehouse;
        }
        return null;
    }

    public static void selectionOfWarehouse(List <Warehouse> almacenes) {
        if(almacenes.isEmpty()){
            System.out.println("\tError: Cree un almacen para poder seleccionarlo");
            return;
        }

        String id;
        int op;
        Warehouse almacen;
        do{
            System.out.print("\tIngrese el ID del almacen: ");
            id = scan.readString();
            almacen = findWarehouse(almacenes, id);

            if(almacen == null) {
                System.out.println("\tNo existe ningun almacen con ese ID");
            } else {
                boolean repeat = true;

                do{
                    System.out.println("\n\t"+almacen.getId());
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
                                System.out.println("\tAlmacen vacio: Agregue productos para poder buscarlos");
                                break;
                            }

                            boolean again = true;
                            while(again){
                                String productoID;
                                Product producto;

                                System.out.println("\n\tBUSCAR UN PRODUCTO");
                                System.out.println("----------------------------------------");
                                System.out.print("\tIngrese el ID del elemento a buscar: ");
                                productoID = scan.readString();
                                producto = almacen.findProduct(productoID);
                                if(producto != null) {
                                    System.out.println(producto);
                                } else {
                                    System.out.println("\tNo existe un producto con ese ID");
                                }
                                System.out.print("\n\t¿Desea ingresar otro ID? (Y/N): ");
                                if(!scan.confirmationReader())
                                    again = false;
                            }
                        }
                        case 3 -> {
                            do{
                                int addOp;
                                System.out.println("\n\tAGREGAR UN PRODUCTO");
                                System.out.println("----------------------------------------");
                                System.out.println("\t1. Agregar a un producto");
                                System.out.println("\t2. Ingresar un nuevo producto");
                                System.out.print("\tSeleccione una opcion: ");
                                addOp = scan.readInt();
                                while(addOp < 1 || addOp > 2) {
                                    System.out.print("\tPor favor, seleccione una opción válida: ");
                                    addOp = scan.readInt();
                                }
                                switch(addOp) {
                                    case 1 -> {
                                        if(almacen.isEmpty()) {
                                            System.out.println("\tAlmacen vacio, no es posible agregar a un producto");
                                            break;
                                        }
                                        String productoID;
                                        Product producto;

                                        System.out.print("\tIngrese el ID del producto: ");
                                        productoID = scan.readString();
                                        producto = almacen.findProduct(productoID);
                                        if(producto != null) {
                                            int amount;
                                            System.out.println(producto);
                                            System.out.print("\tIngrese la cantidad de producto a agregar: ");
                                            amount = scan.readInt(true);
                                            almacen.addProduct(productoID, amount);
                                            System.out.println("\tProducto agregado");
                                        } else {
                                            System.out.println("\tNo existe un producto con ese ID");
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
                                        System.out.print("\tIngrese la descripcion del producto: ");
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
                                            System.out.println("\tError: Ya existe un producto con ese nombre y descripcion");
                                            System.out.println("\tModifique estos campos para poder agregar el producto");
                                            break;
                                        }
                                        almacen.addProduct(product);
                                        System.out.println("\tProducto agregado exitosamente");
                                    }
                                }
                                System.out.print("\t¿Desea agregar otro producto?(Y/N): ");
                            }while(scan.confirmationReader());
                        }
                        case 4 -> {
                            if(almacen.isEmpty()) {
                                System.out.println("\tAlmacen vacio, no es posible retirar productos");
                                break;
                            }

                            boolean again = false;
                            do {
                                again = false;
                                int delOp;
                                String productoID;
                                Product producto;

                                System.out.println("\n\tELIMINAR UN PRODUCTO");
                                System.out.println("----------------------------------------");
                                System.out.print("\tIngrese el ID del producto: ");
                                productoID = scan.readString();
                                producto = almacen.findProduct(productoID);
                                if(producto != null){
                                    System.out.println(producto);
                                    System.out.println("\n\t1. Retirar de un producto");
                                    System.out.println("\t2. Eliminar producto");
                                    System.out.print("\tSeleccione una opcion: ");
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
                                                    System.out.println("\tProducto retirado exitosamente");
                                                }
                                                else {
                                                    System.out.println("\tLa cantidad a retirar excede la cantidad existente de producto");
                                                    System.out.print("\t¿Desea modificar la cantidad a retirar?(Y/N): ");
                                                    tryAgain = scan.confirmationReader();
                                                }
                                            }while(tryAgain);
                                        } else {
                                            System.out.println("\tEl producto seleccionado no cuenta con unidades para retirar");
                                        }
                                    } else {
                                        almacen.removeAllProduct(productoID);
                                        System.out.println("\tProducto totalmente removido");
                                    }
                                } else {
                                    System.out.println("\tNo existe un producto con ese ID");
                                }
                                if(!almacen.isEmpty()){
                                    System.out.print("\t¿Desea retirar otro producto?(Y/N): ");
                                    again = scan.confirmationReader();
                                }
                            }while(again);
                        }
                        case 5 -> {
                            if(almacen.isEmpty()) {
                                System.out.println("\tAlmacen vacio, no es posible modificar productos");
                                break;
                            }

                            String productoID;
                            Product producto;
                            do{
                                System.out.println("\n\tMODIFICAR UN PRODUCTO");
                                System.out.println("----------------------------------------");
                                System.out.print("\tIngrese el ID del producto a modificar: ");
                                productoID = scan.readString();
                                producto = almacen.findProduct(productoID);
                                if(producto != null) {
                                    do{
                                        System.out.println(producto);
                                        int modOp;
                                        System.out.println("\n\t1. Modificar cantidad");
                                        System.out.println("\t2. Modificar peso por unidad");
                                        System.out.print("\tSeleccione una opcion: ");
                                        modOp = scan.readInt();
                                        while(modOp < 1 || modOp > 2) {
                                            System.out.println("\tPor favor, seleccione una opción válida: ");
                                            modOp = scan.readInt();
                                        }
                                        if(modOp == 1) {
                                            int amount;
                                            System.out.print("\tIngrese la nueva cantidad: ");
                                            amount = scan.readInt(true);
                                            producto.setAmount(amount);
                                            System.out.println("\tCantidad actualizada");
                                        } else {
                                            double weightPerUnit;
                                            System.out.print("\tIngrese el nuevo peso: ");
                                            weightPerUnit = scan.readDouble(true);
                                            while (weightPerUnit <= 0) {
                                                System.out.print("\tPor favor, ingrese un valor positivo mayor a 0: ");
                                                weightPerUnit = scan.readDouble(true);
                                            }
                                            producto.setWeightPerUnit(weightPerUnit);
                                            System.out.println("\tPeso por unidad actualizado");
                                        }
                                        System.out.print("\t¿Desea modificar otra caracteristica?(Y/N): ");
                                    }while(scan.confirmationReader());
                                } else {
                                    System.out.println("\tNo existe un producto con ese ID");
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
        System.out.println("\tRegresando al menu de almacenes...");
    }

    public static void newWarehouse(List<Warehouse> almacenes) {
        String street;
        int number;
        String suburb;
        String zipCode;
        String city;
        String phoneNumber;
        Address address;
        System.out.println("\n\tIngrese la calle donde se ubica el nuevo almacen");
        System.out.print("\t");
        street = scan.readString();
        System.out.println("\tIngrese el numero exterior");
        System.out.print("\t");
        number = scan.readInt(true);
        System.out.println("\tIngrese el suburbio donde esta ubicado");
        System.out.print("\t");
        suburb = scan.readString();
        System.out.println("\tIngrese codigo postal");
        System.out.print("\t");
        zipCode = scan.readString();
        System.out.println("\tIngrese la ciudad donde esta ubicado");
        System.out.print("\t");
        city = scan.readString();
        System.out.println("\tIngrese el numero de telefono");
        System.out.print("\t");
        phoneNumber = scan.readString();
        address = new Address(street, number, suburb, zipCode, city, phoneNumber);
        almacenes.add(new Warehouse(address));
        System.out.println("\tAlmacen creado exitosamente");
    }

    public static void deleteWarehouse(List<Warehouse> almacenes) {
        if(almacenes.isEmpty()) {
            System.out.println("\tNo hay ningun almacen registrado actualmente");
            return;
        } 

        boolean again = false;
        do{
            again = false;
            String id;
            Warehouse warehouse;
            System.out.print("\tIngrese el ID del almacen a eliminar: ");
            id = scan.readString();
            warehouse = findWarehouse(almacenes, id);

            if(warehouse != null) {
                almacenes.remove(warehouse);
                System.out.println("\tEl almacen ha sido eliminado exitosamente");
            } else {
                System.out.println("\tNo hay ningun almacen registrado con ese ID");
            }

            if(!almacenes.isEmpty()){
                System.out.println("\t¿Desea eliminar otro almacen?(Y/N)");
                again = scan.confirmationReader();
            } 
        }while(again && !almacenes.isEmpty());
    }

    public static void searchProduct(List<Warehouse> almacenes) {
        if(almacenes.isEmpty()) {
            System.out.println("\tError, no hay ningun almacen registrado actualmente");
            return;
        } 

        String name;
        int count = 0;
        System.out.print("\tIngrese el nombre del elemento a buscar: ");
        name = scan.readString();

        for (Warehouse warehouse : almacenes) {
            List<Product> coincidences = warehouse.findByName(name);
            if (!coincidences.isEmpty()) {
                System.out.println("\t" + warehouse.getId());
                warehouse.showAddress();
                for (Product product : coincidences) {
                    count++;
                    System.out.println(product);
                }
                System.out.println("---------------------------------");
            }
        }

        if (count == 0) {
            System.out.println("\tNo se encontro ningun producto con ese nombre");
        }
    }
}
