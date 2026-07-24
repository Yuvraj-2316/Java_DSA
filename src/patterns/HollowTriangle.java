class HollowTriangle{
    public static void main(String[] args) {
        int n=5;
        for(int row=1;row<=n;row++){
            for(int space=1;space<=n-row;space++){
                System.out.print(" ");
            }
            if(row==1|| row==n){
            for(int star=1;star<=2*row-1;star++){
                System.out.print("*");
            }
            }else{
                System.out.print("*");
                for(int space=1;space<=2*row-3;space++){
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
            
        }
}
}