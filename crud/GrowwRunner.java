class GrowwRunner {

    public static void main(String[] args){

        GrowwService service = new GrowwService();

        GrowwUser g1 = new GrowwUser();
        g1.setName("pranam");
        g1.setEmail("pranam@groww");
        g1.setPan("ABCDE1234F");
        g1.setBalance(10000);

        boolean r1 = service.createAccount(g1);
        System.out.println("groww1 " + r1);
        service.getDetails();


        GrowwUser g2 = new GrowwUser();
        g2.setName("sathwik");
        g2.setEmail("sathwik@groww");
        g2.setPan("XYZAB5678K");
        g2.setBalance(5000);

        boolean r2 = service.createAccount(g2);
        System.out.println("groww2 " + r2);
        service.getDetails();
    }
}