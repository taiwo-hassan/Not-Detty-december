
guest=int(input("enter Number of Guest"))
remain=guest
pizza =int(input('''**************\nenter pizza type\n 1.Sapa type \n 2.Small Money \n3. Big boys \n 4.Odogwu\n**************   : '''))
buy=0
price=0
slices=0

match (pizza) :
 case 1 : 
        if (guest% 4 == 0) :
                buy= guest//4
                price= buy * 2500
                print("**************\nNumbers of boxes to buy = ",buy ,"\n Number left over slicess after serving = ",slices," \n Price = ", price, "\n **************")

        else :
            while(guest % 4 != 0) : 
                    guest+=1
                    buy= guest//4
                    price= buy * 2500
                    slices= guest - remain

            print("**************\nNumbers of boxes to buy = ",buy ,"\n Number left over slicess after serving = ",slices," \n Price = ", price, "\n **************")
            

 case 2 : 
    if (guest % 6 == 0) :
            buy= guest//6
            price= buy * 2900
            print("**************\nNumbers of boxes to buy = ",buy ,"\n Number left over slicess after serving = ",slices," \n Price = ", price, "\n **************")

    else :
      while(guest %6 != 0) :
                guest+=1
                buy= guest//6
                price= buy * 2900
                slices= guest - remain

      print("**************\nNumbers of boxes to buy = ",buy ,"\n Number left over slicess after serving = ",slices," \n Price = ", price, "\n **************")

      

 case 3 : 
        if (guest % 8 == 0) :
                buy= guest//8
                price= buy * 4000
                print("**************\nNumbers of boxes to buy = ",buy ,"\n Number left over slicess after serving = ",slices," \n Price = ", price, "\n **************")

        else :
            while(guest % 8 != 0) : 
                        guest+=1
                        buy= guest//8
                        price= buy * 4000
                        slices= guest - remain

            print("**************\nNumbers of boxes to buy = ",buy ,"\n Number left over slicess after serving = ",slices," \n Price = ", price, "\n **************")

            

 case 4 : 
        if (guest % 12 == 0) :
            buy= guest//12
            price= buy * 5200
            print("**************\nNumbers of boxes to buy = ",buy ,"\n Number left over slicess after serving = ",slices," \n Price = ", price, "\n **************")

        else :
             while(guest % 12 != 0) :
                        guest+=1
                        buy= guest//12
                        price= buy * 5200
                        slices= guest - remain
             print("**************\nNumbers of boxes to buy = ",buy ,"\n Number left over slicess after serving =  \n Price = ", price, "\n **************")





