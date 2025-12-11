package com.example.springbootdemo;

//import com.example.springbootdemo.model.Category;
//import com.example.springbootdemo.model.Product;
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.EntityManagerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
//import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//import java.util.List;

@SpringBootApplication
public class SpringbootDemoApplication {
    public static void main(String[] args) {
        ConfigurableApplicationContext context =
            SpringApplication.run(SpringbootDemoApplication.class, args);
        //-----------------------
        System.out.println("Программа работает <UNK> <UNK>");

        //---- создадим EntityManager для того чтобы поработать с БД
      //  EntityManagerFactory emf = context.getBean(EntityManagerFactory.class);
     //   EntityManager em = emf.createEntityManager();
      //  try {
     //       em.getTransaction().begin();

//            Category category = Category.builder()
//                            .name("Pizza")
//                            .description("Section for delicious pizza")
//                            .build();
           // em.persist(category);
      //     Category category = em.find(Category.class, 2L);
//            Product product1 = Product.builder()
//                            .name("Pizza Assorti")
//                            .description("Pizza Assorti with various ingredients")
//                    .price(452.0)
//                    .category(category)
//                    .build();
//
//            Product product2= Product.builder()
//                        .name("Pepperoni pizza")
//                        .description("The main ingredient of aitsa pipeloni is delicious cheese.")
//                        .price(350.0)
//                        .category(category)
//                    .build();
//
//            Product product3 = Product.builder()
//                    .name("Sausage Pizza")
//                    .description("A perfect combination of Italian cheese and sausage")
//                    .price(680.0)
//                    .category(category)
//                    .build();
//
//            category.addProductCategory(product1);
//            category.addProductCategory(product2);
//            category.addProductCategory(product3);
//            em.persist(category);
            // em.persist(product1);
           // em.persist(product2);
           // em.persist(product3);

            //Product product = em.find(Product.class, 1L);
       //     em.remove(category);
           /* List<Product> products = category.getProducts();
            System.out.println(category.getId() + " : " + category.getName());
            for (Product product : products) {
                System.out.println(product.getId() + " : " + product.getName());
            }*/

      //      em.getTransaction().commit();
     //  } catch (Exception e) {
      //      System.out.println("Произошла ошибка, при работе c БД. Произощел откат тразакции rollback\n" + e.getMessage());
      //      em.getTransaction().rollback();
     //   } finally {
      //      em.close();
     //   }

    }
}
