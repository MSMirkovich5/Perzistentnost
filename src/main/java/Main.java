import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.math.BigDecimal;

public class Main {
    private static final SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

    public static void main(String[] args) {
        Product product = new Product("Laptop",new BigDecimal("1200"));
        addProduct(product);
        updateProduct(1L, new BigDecimal("1500"));
        deleteProduct(1L);
        sessionFactory.close();
    }
    public static void addProduct(Product product){
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        try{
            transaction = session.beginTransaction();
            session.persist(product);
            transaction.commit();
            System.out.println("Product added successfully!");
        } catch(Exception e){
            if(transaction != null){
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    public static void updateProduct(Long id, BigDecimal price){
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        try{
            transaction = session.beginTransaction();
            Product product = session.get(Product.class,id);
            if (product != null){
                product.setPrice(price);
                session.merge(product);
                System.out.println("Product updated successfully!");
            }
            transaction.commit();
        } catch(Exception e){
            if(transaction != null){
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    public static void deleteProduct(Long id){
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        try{
            transaction = session.beginTransaction();
            Product product = session.get(Product.class,id);
            if (product != null){
                session.remove(product);
                System.out.println("Product deleted successfully!");
            }
            transaction.commit();
        } catch(Exception e){
            if(transaction != null){
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
