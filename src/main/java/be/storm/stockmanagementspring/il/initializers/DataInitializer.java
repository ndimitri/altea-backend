package be.storm.stockmanagementspring.il.initializers;


import be.storm.stockmanagementspring.dal.repositories.ArticleRepository;
import be.storm.stockmanagementspring.dal.repositories.CategoryRepository;
import be.storm.stockmanagementspring.dal.repositories.RoleRepository;
import be.storm.stockmanagementspring.dal.repositories.StockMovementRepository;
import be.storm.stockmanagementspring.dal.repositories.StockRepository;
import be.storm.stockmanagementspring.dal.repositories.person.UserRepository;
import be.storm.stockmanagementspring.dl.entities.Article;
import be.storm.stockmanagementspring.dl.entities.Category;
import be.storm.stockmanagementspring.dl.entities.Role;
import be.storm.stockmanagementspring.dl.entities.Stock;
import be.storm.stockmanagementspring.dl.entities.StockMovement;
import be.storm.stockmanagementspring.dl.entities.enums.StockMovementType;
import be.storm.stockmanagementspring.dl.entities.enums.VAT;
import be.storm.stockmanagementspring.dl.entities.person.User;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

  private final ArticleRepository articleRepository;
  private final CategoryRepository categoryRepository;
  private final StockRepository stockRepository;
  private final StockMovementRepository stockMovementRepository;
  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  private final RoleRepository roleRepository;


  @Override
  public void run(String... args) throws Exception {
   if(categoryRepository.count() == 0){
     Category category1 = new Category(UUID.randomUUID(), "Jeux vidéo");
     Category category2 = new Category(UUID.randomUUID(), "Livres");
     Category category3 = new Category(UUID.randomUUID(), "Films");
     List<Category> categories = List.of(category1, category2, category3);
     categoryRepository.saveAll(categories);
   }


   if(articleRepository.count() == 0){
     List<Category> categoryList = categoryRepository.findAll();
     Article article1 = new Article(UUID.randomUUID(), "Dragon ball sparkling zero", 5000L,
         VAT.TWENTY_ONE, "dragon-ball.jpg", categoryList.stream().filter(c -> c.getDesignation().equals("Jeux vidéo")).findFirst().orElseThrow());
     Article article2 = new Article(UUID.randomUUID(), "sun Tzu, l'art de la guerre", 500L,
         VAT.TWENTY_ONE, "", categoryList.stream().filter(c -> c.getDesignation().equals("Livres")).findFirst().orElseThrow());
     Article article3 = new Article(UUID.randomUUID(), "Le dernier samurai", 3000L,
         VAT.TWENTY_ONE, "", categoryList.stream().filter(c -> c.getDesignation().equals("Films")).findFirst().orElseThrow());

     Article article4 = new Article(UUID.randomUUID(), "Equalizer", 1500L,
         VAT.TWENTY_ONE, "", categoryList.stream().filter(c -> c.getDesignation().equals("Films")).findFirst().orElseThrow());

     articleRepository.saveAll(List.of(article1, article2, article3, article4));
   }

   if(stockMovementRepository.count() == 0){
     List<Article> articles = articleRepository.findAll();

     StockMovement stockMovement1 = new StockMovement(UUID.randomUUID(), StockMovementType.STOCK_IN, 10 , LocalDateTime.now(),
         articles.stream().filter(a -> a.getDesignation().equals("Dragon ball sparkling zero")).findFirst().orElseThrow());

     StockMovement stockMovement2 = new StockMovement(UUID.randomUUID(), StockMovementType.STOCK_IN, 15 , LocalDateTime.now(),
         articles.stream().filter(a -> a.getDesignation().equals("sun Tzu, l'art de la guerre")).findFirst().orElseThrow());

     StockMovement stockMovement3 = new StockMovement(UUID.randomUUID(), StockMovementType.STOCK_IN, 20 , LocalDateTime.now(),
         articles.stream().filter(a -> a.getDesignation().equals("Le dernier samurai")).findFirst().orElseThrow());

     StockMovement stockMovement4 = new StockMovement(UUID.randomUUID(), StockMovementType.STOCK_IN, 40 , LocalDateTime.now(),
         articles.stream().filter(a -> a.getDesignation().equals("Equalizer")).findFirst().orElseThrow());



     Stock stock1 = new Stock(UUID.randomUUID(), stockMovement1.getQuantity(), articles.stream().filter(a -> a.getDesignation().equals("Dragon ball sparkling zero")).findFirst().orElseThrow());
     Stock stock2 = new Stock(UUID.randomUUID(), stockMovement2.getQuantity(), articles.stream().filter(a -> a.getDesignation().equals("sun Tzu, l'art de la guerre")).findFirst().orElseThrow());
     Stock stock3 = new Stock(UUID.randomUUID(), stockMovement3.getQuantity(), articles.stream().filter(a -> a.getDesignation().equals("Le dernier samurai")).findFirst().orElseThrow());
     Stock stock4 = new Stock(UUID.randomUUID(), stockMovement4.getQuantity(), articles.stream().filter(a -> a.getDesignation().equals("Equalizer")).findFirst().orElseThrow());

     stockRepository.saveAll(List.of(stock1, stock2, stock3, stock4));

     stockMovementRepository.saveAll(List.of(stockMovement1, stockMovement2, stockMovement3, stockMovement4));
   }

   if(roleRepository.count()==0){
     List<Role> roles = List.of(
         new Role(UUID.randomUUID(), "ADMIN"),
         new Role(UUID.randomUUID(), "USER")
     );
     roleRepository.saveAll(roles);
   }
   if(userRepository.count()==0){
     String password = passwordEncoder.encode("Test1234=");
     User admin = new User(
         UUID.randomUUID(),
         "Admin",
         "Admin" ,
         "Admin@test.com",
         password);
     admin.addRole(roleRepository.findByName("ADMIN").orElseThrow());

     User user = new User(
         UUID.randomUUID(),
         "User",
         "User" ,
         "User@test.com",
         password);
     admin.addRole(roleRepository.findByName("USER").orElseThrow());

     userRepository.saveAll(List.of(admin, user));

   }

  }
}
