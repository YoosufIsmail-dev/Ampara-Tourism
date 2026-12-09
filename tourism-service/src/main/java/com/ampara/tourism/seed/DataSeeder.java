package com.ampara.tourism.seed;

import com.ampara.tourism.entity.*;
import com.ampara.tourism.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@Order(1)
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private final AttractionRepository attractionRepository;
    private final HotelRepository hotelRepository;
    private final UserRepository userRepository;
    private final HotelRoomRepository hotelRoomRepository;
    private final FoodItemRepository foodItemRepository;
    private final FacilityRepository facilityRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${app.admin.password}")
    private String adminPassword;

    public DataSeeder(
            AttractionRepository attractionRepository,
            HotelRepository hotelRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            HotelRoomRepository hotelRoomRepository,
            FoodItemRepository foodItemRepository,
            FacilityRepository facilityRepository) {
        this.attractionRepository = attractionRepository;
        this.hotelRepository = hotelRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.hotelRoomRepository = hotelRoomRepository;
        this.foodItemRepository = foodItemRepository;
        this.facilityRepository = facilityRepository;
    }

    @Override
    public void run(String... args) {
        seedAdmin();
        seedAttractions();
        seedDataForAllTowns();
    }

    private void seedAdmin() {
        String encodedPassword = passwordEncoder.encode(adminPassword);
        Optional<User> existingAdmin = userRepository.findByEmail(adminEmail);

        User admin;
        if (existingAdmin.isPresent()) {
            admin = existingAdmin.get();
            admin.setPassword(encodedPassword);
            log.info("✅ Admin Password UPDATED -> email: {}", adminEmail);
        } else {
            admin = new User("Admin", adminEmail, encodedPassword, Role.ADMIN);
            log.info("✅ New Admin CREATED -> email: {}", adminEmail);
        }
        userRepository.save(admin);
    }

    private void seedDataForAllTowns() {
        if (hotelRepository.count() > 0) return;

        // 1. AMPARA TOWN
        seedTownData("Ampara Town",
            new double[][]{
                {7.291470283188131, 81.67316402847031}, {7.291115015661814, 81.68369230492848}, {7.292843299206355, 81.68193288150516}, {7.2907608848472405, 81.67129303710276}, {7.2296800133742485, 81.53390783537074}
            },
            new double[][]{
                {7.291977348630188, 81.674500202393}, {7.298343920684901, 81.68890861392589}, {7.292085823395996, 81.6750372285398}, {7.291527114854091, 81.67339540469321},
                {7.291904908326293, 81.67440176955363}, {7.297956391852276, 81.68901938232604}, {7.291315408415778, 81.67319769169396}, {7.2998528217665335, 81.67687630836983},
                {7.299599612963695, 81.68966421330282}, {7.290320568053095, 81.67291984080268}, {7.298297934326168, 81.67575601694075},
                {7.291440976594911, 81.67718720643799}, {7.307346957915673, 81.66937364288812},
                {7.296984238941473, 81.67715603563043}
            },
            new String[]{"Samurai Family Restaurant", "Cafe La Royal Ampara", "Galley kitchen", "Galoya Lake Front PUB & Resturant", "Gal Oya Gateway"},
            new String[]{
                "https://images.unsplash.com/photo-1566073771259-6a8506099945?w=800&q=80",
                "https://images.unsplash.com/photo-1582719508461-905c673771fd?w=800&q=80",
                "https://images.unsplash.com/photo-1520250497591-112f2f40a3f4?w=800&q=80",
                "https://images.unsplash.com/photo-1571896349842-33c89424de2d?w=800&q=80",
                "https://images.unsplash.com/photo-1551882547-ff40c63fe5fa?w=800&q=80"
            },
            new double[]{4500.0, 6000.0, 3500.0, 4000.0, 7500.0},
            new String[]{"Rice & Curry", "City Kottu", "Chicken Biriyani", "Veg Fried Rice", "Egg Parotta", "Seafood Noodles", "Masala Dosa", "Hoppers", "Fish Curry", "Short Eats"},
            new double[]{900.0, 1000.0, 1500.0, 900.0, 800.0, 1100.0, 700.0, 600.0, 700.0, 500.0}
        );

        // 2. AKKARAIPATTU
        seedTownData("Akkaraipattu",
            new double[][]{ {7.229761588948697, 81.86168432217382}, {7.233458269629428, 81.86047028144796}, {7.2286998764637405, 81.86183279941167}, {7.224075658142272, 81.86142034180843}, {7.215431659497144, 81.8553656728453} },
            new double[][]{
                {7.219514918086557, 81.85001709251861}, {7.22092736764114, 81.85004354469037}, {7.221265268591913, 81.85008109145816}, {7.219508719378962, 81.84969732398359},
                {7.2191587633440015, 81.84983816446291}, {7.2203892573076445, 81.84990519092887}, {7.219498075601323, 81.84957930679131}, {7.219477423354374, 81.84982916694334},
                {7.227870589590333, 81.85130076448722}, {7.21813869809758, 81.84982895853899}, {7.218303677115427, 81.84971630575748},
                {7.2224653860616534, 81.84988310437619}, {7.229894633090334, 81.85076286894521},
                {7.216696811547404, 81.8533225187869}
            },
            new String[]{"Mango Garden Beach Resort", "Jasal Beach Guest House", "FN Beach Resort", "Maple leaf seaside villa", "Kings"},
            new String[]{
                "https://images.unsplash.com/photo-1540541338287-41700207dee6?w=800&q=80",
                "https://images.unsplash.com/photo-1596394516093-501ba68a0ba6?w=800&q=80",
                "https://images.unsplash.com/photo-1590490360182-c33d57733427?w=800&q=80",
                "https://images.unsplash.com/photo-1611892440504-42a792e24d32?w=800&q=80",
                "https://images.unsplash.com/photo-1512918728675-ed5a9ecdebfd?w=800&q=80"
            },
            new double[]{5500.0, 4800.0, 4000.0, 6000.0, 2500.0},
            new String[]{"Biriyani", "Beach Kottu", "Prawn Curry", "Veg Rice", "Chicken Fried Rice", "Parotta", "Idli", "Dosa", "Seafood Platter", "Tea & Snacks"},
            new double[]{1500.0, 1100.0, 1800.0, 900.0, 1200.0, 600.0, 500.0, 700.0, 2500.0, 300.0}
        );

        // 3. KALMUNAI
        seedTownData("Kalmunai",
            new double[][]{ {7.4017936250935215, 81.84217471030891}, {7.399070577617174, 81.83188087823571}, {7.44097940445325, 81.81273337176385}, {7.44023409134995, 81.82187121416388}, {7.412708778002483, 81.82860037829147} },
            new double[][]{
                {7.415404949236294, 81.82578285077862}, {7.413004688204025, 81.82698252270052}, {7.415731079653302, 81.82395272867956}, {7.419572487758349, 81.82305992267794},
                {7.4169994987226024, 81.82465722303088}, {7.403822245311051, 81.83127809143717}, {7.4192558287966, 81.82294363844179}, {7.4163581941736245, 81.82364128063894},
                {7.420342713709461, 81.8223453356547}, {7.417014435895244, 81.82334500921}, {7.416425055267629, 81.82363727980719},
                {7.414157049729139, 81.82632481843886}, {7.414525104269118, 81.82618338056092},
                {7.414315397829184, 81.82499104786496}
            },
            new String[]{"Pop in Taste Beach Resort", "Villa LUXEZ", "Moon Village Hotel", "RAMFORD CHICKEN", "Althab Hotel Kalmunai"},
            new String[]{
                "https://images.unsplash.com/photo-1499793983690-e29da59ef1c2?w=800&q=80",
                "https://images.unsplash.com/photo-1578683010236-d716f9a3f461?w=800&q=80",
                "https://images.unsplash.com/photo-1564501049412-61c2a3083791?w=800&q=80",
                "https://images.unsplash.com/photo-1576675784201-0e142b423952?w=800&q=80",
                "https://images.unsplash.com/photo-1595576508898-0ad5c879a061?w=800&q=80"
            },
            new double[]{6500.0, 5500.0, 4500.0, 7000.0, 3500.0},
            new String[]{"Seafood Rice", "Kottu", "Beef Biriyani", "Veg Noodles", "Fish Parotta", "Prawn Curry", "Masala Dosa", "Hoppers", "Chicken Fried Rice", "Samosa"},
            new double[]{1800.0, 1000.0, 1600.0, 900.0, 1200.0, 2000.0, 700.0, 600.0, 1100.0, 400.0}
        );

        // 4. SAINTHAMARUTHU
        seedTownData("Sainthamaruthu",
            new double[][]{ {7.395309083381192, 81.84346872511144}, {7.39415179423865, 81.84407143608858}, {7.3987927468400825, 81.83259607899312}, {7.396027171446172, 81.83361589498665}, {7.3905779064007735, 81.8354407672216} },
            new double[][]{
                {7.3958144191579205, 81.8333597916205}, {7.3913198128501465, 81.83527810678439}, {7.3984430628569955, 81.83286141346257}, {7.388179115758423, 81.83581247979109},
                {7.395829629318449, 81.83331704194332}, {7.391095878238984, 81.83530010312552}, {7.3882323145620665, 81.83583393747534}, {7.3983862903716044, 81.83282846445455},
                {7.387503587791108, 81.83654883251941}, {7.391978971785948, 81.83535642981197}, {7.395220850283079, 81.83378466261435},
                {7.389662423903932, 81.83532510682163}, {7.389656399967575, 81.83543782945081},
                {7.397141872321346, 81.84217213563232}
            },
            new String[]{"Sea Breeze Hotel & Restaurant", "Filfil Marine", "KFC", "RED Chilli Hotel", "Beast Burgers & juice bar"},
            new String[]{
                "https://images.unsplash.com/photo-1520250497591-112f2f40a3f4?w=800&q=80",
                "https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=800&q=80",
                "https://images.unsplash.com/photo-1618773928121-c32242e63f39?w=800&q=80",
                "https://images.unsplash.com/photo-1566665797739-1674de7a421a?w=800&q=80",
                "https://images.unsplash.com/photo-1590490360182-c33d57733427?w=800&q=80"
            },
            new double[]{5000.0, 4500.0, 5500.0, 3800.0, 6000.0},
            new String[]{"Saint Hoppers", "Beach Kottu", "Chicken Biriyani", "Veg Rice", "Egg Parotta", "Seafood Noodles", "Dosa", "Fish Curry", "Fried Rice", "Short Eats"},
            new double[]{900.0, 1100.0, 1500.0, 800.0, 700.0, 1200.0, 600.0, 1400.0, 1000.0, 500.0}
        );

        // 5. NINTAVUR
        seedTownData("Nintavur",
            new double[][]{ {7.345301332839852, 81.86037287632259}, {7.354552338695574, 81.84425828400542}, {7.356420564661053, 81.84562412296461}, {7.328406234853478, 81.86405247054253}, {7.332240637493668, 81.86303511368722} },
            new double[][]{
                {7.3574342065136005, 81.84564270416467}, {7.354137565380271, 81.84598717714306}, {7.3561091458759975, 81.84588079144847}, {7.354456546311397, 81.8460124644671},
                {7.3574342065136005, 81.84564270416467}, {7.354137565380271, 81.84598717714306}, {7.354456546311397, 81.8460124644671}, {7.3561091458759975, 81.84588079144847},
                {7.353547081656651, 81.85686072446958}, {7.349685349772929, 81.84599743299904}, {7.354997230106974, 81.84510053561522},
                {7.326461878728167, 81.84789349305142}, {7.354178483586045, 81.8459391691047},
                {7.338418954807254, 81.84672464581357}
            },
            new String[]{"Nintavur Beach Rest", "Elient Food Court", "Meet N Eat Food Court", "Halfmoon Beach Resort", "Alahaapuri Beach Resort"},
            new String[]{
                "https://images.unsplash.com/photo-1512918728675-ed5a9ecdebfd?w=800&q=80",
                "https://images.unsplash.com/photo-1540541338287-41700207dee6?w=800&q=80",
                "https://images.unsplash.com/photo-1596394516093-501ba68a0ba6?w=800&q=80",
                "https://images.unsplash.com/photo-1611892440504-42a792e24d32?w=800&q=80",
                "https://images.unsplash.com/photo-1578683010236-d716f9a3f461?w=800&q=80"
            },
            new double[]{4500.0, 5200.0, 3800.0, 6000.0, 2500.0},
            new String[]{"Fish Curry", "Lagoon Kottu", "Chicken Biriyani", "Veg Fried Rice", "Parotta", "Seafood Noodles", "Masala Dosa", "Hoppers", "Prawn Curry", "Snacks"},
            new double[]{700.0, 1000.0, 1600.0, 900.0, 600.0, 1100.0, 700.0, 600.0, 1800.0, 400.0}
        );

        // 6. OLUVIL
        seedTownData("Oluvil",
            new double[][]{ {7.2894095528245835, 81.84941908240569}, {7.286772753270474, 81.84861627568542}, {7.292373535221005, 81.86639707687884}, {7.280301465069725, 81.85262893755214}, {7.287002854164722, 81.853887100952} },
            new double[][]{
                {7.29713797179036, 81.85000649306592}, {7.296905353456001, 81.84995321729976}, {7.290391615754164, 81.86282295096609}, {7.272600167046313, 81.84809684590543},
                {7.29713797179036, 81.85000649306592}, {7.296905353456001, 81.84995321729976}, {7.272600167046313, 81.84809684590543}, {7.272403218383579, 81.84807464233374},
                {7.290313859232109, 81.8578144321137}, {7.2959222699887105, 81.84850193619276}, {7.2907202419270485, 81.85894865097406},
                {7.2938417450687005, 81.84835869246295}, {7.290113666464783, 81.84852352681129},
                {7.287331980973975, 81.84817192029381}
            },
            new String[]{"Green Villa Guest House", "Food Champ", "River Garden", "Vayal Vaadi Oluvil", "Osaka Guest House"},
            new String[]{
                "https://images.unsplash.com/photo-1564501049412-61c2a3083791?w=800&q=80",
                "https://images.unsplash.com/photo-1576675784201-0e142b423952?w=800&q=80",
                "https://images.unsplash.com/photo-1595576508898-0ad5c879a061?w=800&q=80",
                "https://images.unsplash.com/photo-1499793983690-e29da59ef1c2?w=800&q=80",
                "https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=800&q=80"
            },
            new double[]{6000.0, 4500.0, 7000.0, 3500.0, 5000.0},
            new String[]{"Parotta & Curry", "Coastal Kottu", "Fish Curry", "Veg Rice", "Egg Fried Rice", "Seafood Platter", "Dosa", "Hoppers", "Prawn Noodles", "Tea"},
            new double[]{1000.0, 1100.0, 1500.0, 800.0, 900.0, 2200.0, 600.0, 500.0, 1200.0, 300.0}
        );

        // 7. KARAITIVU
        seedTownData("Karaitivu",
            new double[][]{ {7.386553597919084, 81.836494383501}, {7.386128620050794, 81.83674760008428}, {7.385855529976979, 81.83715197636934}, {7.3809124998530775, 81.83838769945612}, {7.385073353080724, 81.83706232861897} },
            new double[][]{
                {7.383047403720692, 81.83786519527325}, {7.3806510763291175, 81.83801826369269}, {7.381906071857843, 81.83848078811789}, {7.3929714427946625, 81.83584149515245},
                {7.383047403720692, 81.83786519527325}, {7.3806510763291175, 81.83801826369269}, {7.3929714427946625, 81.83584149515245}, {7.381906071857843, 81.83848078811789},
                {7.369574571680335, 81.84310200201571}, {7.376540178359216, 81.83914137118917}, {7.382163456149048, 81.83829912025416},
                {7.359170971072122, 81.84527986582594}, {7.359170971072122, 81.84527986582594},
                {7.3822380981479165, 81.84752049327852}
            },
            new String[]{"Pizza Hut Karaitivu", "Mubarak Hotel", "Bismillah Restaurant", "London Guest Inn", "KBC CHICKEN"},
            new String[]{
                "https://images.unsplash.com/photo-1618773928121-c32242e63f39?w=800&q=80",
                "https://images.unsplash.com/photo-1566665797739-1674de7a421a?w=800&q=80",
                "https://images.unsplash.com/photo-1590490360182-c33d57733427?w=800&q=80",
                "https://images.unsplash.com/photo-1520250497591-112f2f40a3f4?w=800&q=80",
                "https://images.unsplash.com/photo-1566073771259-6a8506099945?w=800&q=80"
            },
            new double[]{4200.0, 5800.0, 7000.0, 3500.0, 2500.0},
            new String[]{"Veg Rice", "Chicken Kottu", "Fish Curry", "Biriyani", "Hoppers", "Short Eats", "Dosa", "Fried Rice", "Parotta", "Snacks"},
            new double[]{1000.0, 1200.0, 1500.0, 1600.0, 800.0, 500.0, 700.0, 900.0, 600.0, 400.0}
        );

        // 8. SAMMANTHURAI
        seedTownData("Sammanthurai",
            new double[][]{ {7.370086247705577, 81.81191365335262}, {7.369901688820312, 81.80566752563526}, {7.3626524301149745, 81.80539296938855}, {7.3621009433051885, 81.8040319546952}, {7.3642892909659965, 81.79273347785444} },
            new double[][]{
                {7.36280650749722, 81.80540685099871}, {7.362261168267598, 81.80466393740456 }, {7.362446421992717, 81.80147083214744}, {7.362363607606798, 81.80473324745991},
                {7.362806507494051, 81.8053746644552}, {7.3622924843820705, 81.80477445494472}, {7.362858680538951, 81.80156925091146}, {7.362450412135391, 81.80150033644738},
                {7.36869870465893, 81.81282272212627}, {7.37073616588577, 81.8123573958482}, {7.36600436565598, 81.81090262214333},
                {7.362449628029988, 81.80160909961103}, {7.364987290958452, 81.79382967971424},
                {7.365196169565559, 81.81134979373502}
            },
            new String[]{"BIG CHEF", "Healthy Food Centre", "Kadaffi Hotel", "Hijras Hotel", "Raheem's FOOD HUB"},
            new String[]{
                "https://images.unsplash.com/photo-1540541338287-41700207dee6?w=800&q=80",
                "https://images.unsplash.com/photo-1596394516093-501ba68a0ba6?w=800&q=80",
                "https://images.unsplash.com/photo-1590490360182-c33d57733427?w=800&q=80",
                "https://images.unsplash.com/photo-1611892440504-42a792e24d32?w=800&q=80",
                "https://images.unsplash.com/photo-1512918728675-ed5a9ecdebfd?w=800&q=80"
            },
            new double[]{3800.0, 5000.0, 4500.0, 3000.0, 8500.0},
            new String[]{"Biriyani", "Spice Kottu", "Veg Meal", "Chicken Curry", "Parotta", "Hoppers", "Dosa", "Fried Rice", "Noodles", "Short Eats"},
            new double[]{1600.0, 1000.0, 900.0, 1500.0, 600.0, 700.0, 500.0, 900.0, 1000.0, 400.0}
        );

        // 9. ADDALAICHENAI
        seedTownData("Addalaichenai",
            new double[][]{ {7.255354371755808, 81.86372869235538}, {7.251138846145662, 81.86346448836782}, {7.236847341785443, 81.85243678302288}, {7.24645117984311, 81.86358464310078}, {7.24726310447996, 81.86355124951073} },
            new double[][]{
                {7.2490835393006465, 81.85451534478945}, {7.251865103356338, 81.85443457425708}, {7.2512140036772665, 81.85453669331275}, {7.220234922108581, 81.8495091712949},
                {7.2490835393006465, 81.85451534478945}, {7.252062479068611, 81.8545451510178}, {7.220234922108581, 81.8495091712949}, {7.2512140036772665, 81.85453669331275},
                {7.254103674080497, 81.85353871971674}, {7.249249325623446, 81.85446024077014}, {7.2520427690593205, 81.85409132912967},
                {7.2566813584113765, 81.85431865249335}, {7.252339034137549, 81.85451177154738},
                {7.28876368521216, 81.84792251154958}
            },
            new String[]{"Restwave Beach Resort", "Beach Guest House Addalaichenai", "Food Champ", "SARAH Beach Resort", "ALHAZM Beach Villa & Resort"},
            new String[]{
                "https://images.unsplash.com/photo-1578683010236-d716f9a3f461?w=800&q=80",
                "https://images.unsplash.com/photo-1564501049412-61c2a3083791?w=800&q=80",
                "https://images.unsplash.com/photo-1576675784201-0e142b423952?w=800&q=80",
                "https://images.unsplash.com/photo-1595576508898-0ad5c879a061?w=800&q=80",
                "https://images.unsplash.com/photo-1499793983690-e29da59ef1c2?w=800&q=80"
            },
            new double[]{5200.0, 3500.0, 4500.0, 2500.0, 6500.0},
            new String[]{"Seafood", "Rice & Curry", "Kottu", "Biriyani", "Hoppers", "Veg Thali", "Fish Curry", "Parotta", "Fried Rice", "Snacks"},
            new double[]{1800.0, 1100.0, 1000.0, 1600.0, 800.0, 1100.0, 1500.0, 600.0, 900.0, 500.0}
        );

        // 10. IRAKKAMAM
        seedTownData("Irakkamam",
            new double[][]{ {7.252209502547411, 81.70783908420047}, {7.249258185347014, 81.72304277418543}, {7.248224545001359, 81.72472488515427}, {7.242677331595224, 81.72599375842434}, {7.241484654920327, 81.72213213980962} },
            new double[][]{
                {7.2515, 81.7160}, {7.2520, 81.7165}, {7.2480, 81.7150}, {7.2530, 81.7170},
                {7.2510, 81.7165}, {7.2490, 81.7140}, {7.2500, 81.7155}, {7.2480, 81.7170},
                {7.2540, 81.7135}, {7.2460, 81.7170}, {7.2500, 81.7130},
                {7.2520, 81.7185}, {7.2480, 81.7195},
                {7.2500, 81.7160}
            },
            new String[]{"Hina Hotel", "Moon Yard Restaurant", "Lake View Restaurant", "Lagoon Bites", "LakeFire Family Restaurant"},
            new String[]{
                "https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=800&q=80",
                "https://images.unsplash.com/photo-1618773928121-c32242e63f39?w=800&q=80",
                "https://images.unsplash.com/photo-1566665797739-1674de7a421a?w=800&q=80",
                "https://images.unsplash.com/photo-1590490360182-c33d57733427?w=800&q=80",
                "https://images.unsplash.com/photo-1520250497591-112f2f40a3f4?w=800&q=80"
            },
            new double[]{3000.0, 3200.0, 4500.0, 5000.0, 2000.0},
            new String[]{"Village Meal", "Fried Rice", "Kottu", "Biriyani", "Hoppers", "Parotta", "Dosa", "Noodles", "Rice & Curry", "Tea"},
            new double[]{900.0, 1000.0, 1000.0, 1500.0, 700.0, 600.0, 500.0, 900.0, 800.0, 300.0}
        );      

        // 11. LAHUGALA
        seedTownData("Lahugala",
            new double[][]{ {6.87581877765153, 81.71437620021139}, {6.872204334074006, 81.72257038615527}, {6.873800000000000, 81.72410000000000}, {6.8860, 81.6640}, {6.8800, 81.6700} },
            new double[][]{
                {6.842011896516478, 81.83236155767138}, {6.875716564078305, 81.83008891471302}, {6.873559121072464, 81.8301473777911}, {6.871918594099035, 81.83021547979806},
                {6.842011896516478, 81.83236155767138}, {6.875716564078305, 81.83008891471302}, {6.871918594099035, 81.83021547979806}, {6.873559121072464, 81.8301473777911},
                {6.878443912007522, 81.71794458845734}, {6.878890503859139, 81.72080809853874}, {6.87883252894752, 81.72282103563404},
                {6.867740493443237, 81.83261393735823}, {6.864787940827263, 81.83258359162653},
                {6.882898616746702, 81.82830305697644}
            },
            new String[]{"Yehen Village eat", "Mihi Guest", "Jungle Resort", "Rest House", "Lake View"},
            new String[]{
                "https://images.unsplash.com/photo-1566073771259-6a8506099945?w=800&q=80",
                "https://images.unsplash.com/photo-1582719508461-905c673771fd?w=800&q=80",
                "https://images.unsplash.com/photo-1520250497591-112f2f40a3f4?w=800&q=80",
                "https://images.unsplash.com/photo-1571896349842-33c89424de2d?w=800&q=80",
                "https://images.unsplash.com/photo-1551882547-ff40c63fe5fa?w=800&q=80"
            },
            new double[]{4500.0, 7500.0, 9000.0, 3000.0, 5500.0},
            new String[]{"Wildlife Cafe", "Packed Lunch", "Rice & Curry", "Kottu", "Hoppers", "BBQ", "Fried Rice", "Noodles", "Parotta", "Snacks"},
            new double[]{800.0, 900.0, 1000.0, 1000.0, 700.0, 2500.0, 900.0, 1000.0, 600.0, 500.0}
        );

        // 12. PANAMA
        seedTownData("Panama",
            new double[][]{ {6.7584541174531445, 81.80666608550061}, {6.758434796753352, 81.80599369533947}, {6.747844793255463, 81.80186090370526}, {6.758673950327443, 81.81156982409753}, {6.7416785751752695, 81.80264753342784} },
            new double[][]{
                {6.87727031187944, 81.82944671528101}, {6.756190669341357, 81.80761906258867}, {6.874090514946314, 81.83013549699375}, {6.871868628324417, 81.8301037500728},
                {6.87727031187944, 81.82944671528101}, {6.756190669341357, 81.80761906258867}, {6.871868628324417, 81.8301037500728}, {6.874090514946314, 81.83013549699375},
                {6.756360612616658, 81.80449962212839}, {6.755957449824123, 81.8104671644588}, {6.75689512755757, 81.8041871505052},
                {6.867367552252051, 81.83266874823865}, {6.864787940827263, 81.83258359162653},
                {6.752164116336962, 81.79346357795082}
            },
            new String[]{"Mango Villa", "Panama Vista Villa homestay unit", "Panama Sambu Cabana", "Cafe Ella", "Aratu Wadiya"},
            new String[]{
                "https://images.unsplash.com/photo-1540541338287-41700207dee6?w=800&q=80",
                "https://images.unsplash.com/photo-1596394516093-501ba68a0ba6?w=800&q=80",
                "https://images.unsplash.com/photo-1590490360182-c33d57733427?w=800&q=80",
                "https://images.unsplash.com/photo-1611892440504-42a792e24d32?w=800&q=80",
                "https://images.unsplash.com/photo-1512918728675-ed5a9ecdebfd?w=800&q=80"
            },
            new double[]{5000.0, 6500.0, 7000.0, 4500.0, 5500.0},
            new String[]{"Seafood Shack", "Fruit Bowl", "Rice & Curry", "Kottu", "Fish & Chips", "Smoothie", "Fried Rice", "Noodles", "Parotta", "Snacks"},
            new double[]{2000.0, 600.0, 1100.0, 1000.0, 1500.0, 500.0, 900.0, 1000.0, 600.0, 400.0}
        );

        // 13. POTTUVIL
        seedTownData("Pottuvil",
            new double[][]{ {6.879828350839607, 81.84354326594908}, {6.883154597062041, 81.84356524910615}, {6.8825144704007135, 81.8443781662392}, {6.880885990085393, 81.82924836102235}, {6.879130173108087, 81.8287938397651} },
            new double[][]{
                {6.8764996350899175, 81.82928195563017}, {6.874585246590598, 81.82966775953453}, {6.873401613821628, 81.83013550681751}, {6.8718014247059696, 81.83015378897444},
                {6.876102933390193, 81.82938839329067}, {6.874585246590598, 81.82966775953453}, {6.8718014247059696, 81.83015378897444}, {6.873401613821628, 81.83013550681751},
                {6.876137988388394, 81.8297167202705}, {6.859018349262896, 81.83221850680182}, {6.859849704925742, 81.83211297610947},
                {6.867201051946047, 81.83271416311071}, {6.864421733190632, 81.83264588521438},
                {6.8787633999467985, 81.82690763562267}
            },
            new String[]{"Jetwing Surf & Safari", "Blue Waters Arugam Bay", "Jetwing Kottukal Beach House", "Bay Leaf", "Blue Moon Rooms"},
            new String[]{
                "https://images.unsplash.com/photo-1578683010236-d716f9a3f461?w=800&q=80",
                "https://images.unsplash.com/photo-1564501049412-61c2a3083791?w=800&q=80",
                "https://images.unsplash.com/photo-1576675784201-0e142b423952?w=800&q=80",
                "https://images.unsplash.com/photo-1595576508898-0ad5c879a061?w=800&q=80",
                "https://images.unsplash.com/photo-1499793983690-e29da59ef1c2?w=800&q=80"
            },
            new double[]{4000.0, 5500.0, 7500.0, 3500.0, 9500.0},
            new String[]{"Food Corner", "Smoothie Bowl", "Biriyani", "Seafood", "Veg Meal", "Hoppers", "Kottu", "Fried Rice", "Parotta", "Dosa"},
            new double[]{1000.0, 800.0, 1600.0, 1800.0, 1000.0, 800.0, 1000.0, 900.0, 600.0, 700.0}
        );

        // 14. ARUGAM BAY
        seedTownData("Arugam Bay",
            new double[][]{ {6.839365597312307, 81.83527394782442}, {6.840818338670879, 81.83330806591205}, {6.839309115298959, 81.83526336591353}, {6.825055469283982, 81.82535391058373}, {6.825392558096936, 81.82682005125072} },
            new double[][]{
                {6.840544387461248, 81.83684724269317}, {6.874838344168726, 81.82967476444637}, {6.873621049778273, 81.83009307829145}, {6.871886638814963, 81.83015110677592},
                {6.8416302825542585, 81.8324028329201}, {6.874838344168726, 81.82967476444637}, {6.871886638814963, 81.83015110677592}, {6.873621049778273, 81.83009307829145},
                {6.837658030870841, 81.83180836211301}, {6.840044190893842, 81.83309045805515}, {6.835220056837618, 81.82936896447333},
                {6.867299437336917, 81.8326909779655}, {6.8646485138478575, 81.83266255837088},
                {6.841151750650996, 81.8330046092097}
            },
            new String[]{"The Hangout Arugam Bay", "Café One Love Arugam Bay Restaurant", "The Hangout Arugam Bay", "Kudakalliya Beach Houses", "Shim Beach Resort"},
            new String[]{
                "https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=800&q=80",
                "https://images.unsplash.com/photo-1618773928121-c32242e63f39?w=800&q=80",
                "https://images.unsplash.com/photo-1566665797739-1674de7a421a?w=800&q=80",
                "https://images.unsplash.com/photo-1590490360182-c33d57733427?w=800&q=80",
                "https://images.unsplash.com/photo-1520250497591-112f2f40a3f4?w=800&q=80"
            },
            new double[]{6500.0, 8500.0, 2500.0, 10500.0, 7000.0},
            new String[]{"Local Kitchen", "Beach Burger", "Kottu", "Breakfast Bowl", "Tuna Steak", "Veg Curry", "Seafood Platter", "Smoothie", "Fried Rice", "Noodles"},
            new double[]{1800.0, 1200.0, 1000.0, 800.0, 2500.0, 1000.0, 2200.0, 600.0, 1100.0, 1000.0}
        );
        
        // 15. THIRUKKOVIL
        seedTownData("Thirukkovil",
            new double[][]{ {7.100113211454031, 81.84194935899656}, {7.104168772633176, 81.84371794244626}, {7.104750831195875, 81.84416560157801}, {7.1042644226013625, 81.84189838750132}, {7.108818933679864, 81.84008124177198} },
            new double[][]{
                {7.1169703834382005, 81.85266005122185}, {7.119458391326947, 81.85231756263524}, {7.126356745169212, 81.84863498558937}, {7.22330736847266, 81.84936238399361},
                {7.1169703834382005, 81.85266005122185}, {7.119458391326947, 81.85231756263524}, {7.22330736847266, 81.84936238399361}, {7.126356745169212, 81.84863498558937},
                {7.115905031604211, 81.85184934911757}, {7.103746101624174, 81.84371944701822}, {7.121617602717451, 81.85192399237295},
                {7.120334112622449, 81.85194173483355}, {7.2166373814287645, 81.84724386041503},
                {7.114221971027111, 81.85217052028185}
            },
            new String[]{"Shathu Nithan", "Annam restaurant", "Chilli Chef", "Vanitha cake shop", "HIMISHAA RESORT"},
            new String[]{
                "https://images.unsplash.com/photo-1566073771259-6a8506099945?w=800&q=80",
                "https://images.unsplash.com/photo-1582719508461-905c673771fd?w=800&q=80",
                "https://images.unsplash.com/photo-1520250497591-112f2f40a3f4?w=800&q=80",
                "https://images.unsplash.com/photo-1571896349842-33c89424de2d?w=800&q=80",
                "https://images.unsplash.com/photo-1551882547-ff40c63fe5fa?w=800&q=80"
            },
            new double[]{3500.0, 4500.0, 5500.0, 8000.0, 2500.0},
            new String[]{"Veg Restaurant", "Fish Curry", "Kottu", "Biriyani", "Hoppers", "Short Eats", "Dosa", "Fried Rice", "Parotta", "Snacks"},
            new double[]{1200.0, 1500.0, 1000.0, 1600.0, 800.0, 500.0, 700.0, 900.0, 600.0, 400.0}
        );

        // 16. UHANA
        seedTownData("Uhana",
            new double[][]{ {7.364242408334437, 81.63232201153305}, {7.362820167869593, 81.63707222129739}, {7.36061447047771, 81.64107025275528}, {7.313074978030572, 81.67542540870272}, {7.35041477126966, 81.65226720527492} },
            new double[][]{
                {7.362973567044721, 81.63691956446127}, {7.362034946283695, 81.6377497491151}, {7.363876686727271, 81.63452969663149}, {7.294404554633141, 81.67308240228833},
                {7.362973567044721, 81.63691956446127}, {7.362034946283695, 81.6377497491151}, {7.294404554633141, 81.67308240228833}, {7.363876686727271, 81.63452969663149},
                {7.3039919451858495, 81.68811285999642}, {7.363088917006047, 81.63613955878527}, {7.361809486313289, 81.63808842074312},
                {7.35899963011774, 81.64297724889268}, {7.358620148727369, 81.6431580800342},
                {7.362605755206497, 81.63601325273298}
            },
            new String[]{"Vishaka Bakers & Vishaka Hotel", "Nilanthi Hotel", "Saliya INN", "Dream Hotel", "SALIYA Cottage"},
            new String[]{
                "https://images.unsplash.com/photo-1540541338287-41700207dee6?w=800&q=80",
                "https://images.unsplash.com/photo-1596394516093-501ba68a0ba6?w=800&q=80",
                "https://images.unsplash.com/photo-1590490360182-c33d57733427?w=800&q=80",
                "https://images.unsplash.com/photo-1611892440504-42a792e24d32?w=800&q=80",
                "https://images.unsplash.com/photo-1512918728675-ed5a9ecdebfd?w=800&q=80"
            },
            new double[]{3800.0, 3000.0, 6500.0, 5000.0, 2500.0},
            new String[]{"Highway Kitchen", "Tea & Snacks", "Rice & Curry", "Kottu", "Hoppers", "Biriyani", "Dosa", "Fried Rice", "Parotta", "Noodles"},
            new double[]{1100.0, 400.0, 1000.0, 1000.0, 700.0, 1500.0, 600.0, 900.0, 600.0, 800.0}
        );

        // 17. DAMANA
        seedTownData("Damana",
            new double[][]{ {6.9309105748126525, 81.55360524377926}, {7.3217599447708155, 81.65975877028173}, {7.200369882974567, 81.65556973512082}, {7.19288567485702, 81.65480903887261}, {7.1588, 81.6391} },
            new double[][]{
                {7.2921890235387465, 81.67441008084245}, {7.251534931583286, 81.7177047559988}, {7.292544573912086, 81.67455251945412}, {7.291475025717479, 81.67329056258644},
                {7.2921890235387465, 81.67441008084245}, {7.251534931583286, 81.7177047559988}, {7.291475025717479, 81.67329056258644}, {7.292544573912086, 81.67455251945412},
                {7.2010368597056456, 81.65586433961872}, {7.2010325537789015, 81.65416323717194}, {7.1978083514611715, 81.65782898836417},
                {7.293993515514625, 81.67674061030408}, {7.293993510923392, 81.67828556508336},
                {7.200729100826972, 81.65463651328106}
            },
            new String[]{"Matara Hotel and Family Restaurant", "Udawaththa Guest and Rest", "Pream Hotel", "Kanda Uda Special", "Green Hotel"},
            new String[]{
                "https://images.unsplash.com/photo-1578683010236-d716f9a3f461?w=800&q=80",
                "https://images.unsplash.com/photo-1564501049412-61c2a3083791?w=800&q=80",
                "https://images.unsplash.com/photo-1576675784201-0e142b423952?w=800&q=80",
                "https://images.unsplash.com/photo-1595576508898-0ad5c879a061?w=800&q=80",
                "https://images.unsplash.com/photo-1499793983690-e29da59ef1c2?w=800&q=80"
            },
            new double[]{4000.0, 4500.0, 5500.0, 3000.0, 4800.0},
            new String[]{"Village Rice & Curry", "Kottu", "Veg Meal", "Hoppers", "Biriyani", "Parotta", "Dosa", "Fried Rice", "Noodles", "Short Eats"},
            new double[]{1200.0, 1000.0, 1000.0, 800.0, 1500.0, 600.0, 700.0, 900.0, 900.0, 400.0}
        );

        // 18. NAVITHANVELI
        seedTownData("Navithanveli",
            new double[][]{ {7.452379603570642, 81.7513970588082}, {7.4214264314205, 81.75467315503693}, {7.420849663629828, 81.75427017675443}, {7.4224, 81.8055}, {7.4164, 81.8115} },
            new double[][]{
                {7.364316961535692, 81.80514706296037}, {7.364129399436019, 81.79593403964329}, {7.365533202146281, 81.80071258993995}, {7.402783042068341, 81.83715558358118},
                {7.364316961535692, 81.80514706296037}, {7.363082020405954, 81.80482756284363}, {7.402783042068341, 81.83715558358118}, {7.365533202146281, 81.80071258993995},
                {7.371588388297821, 81.8127106341411}, {7.366189971302591, 81.7969905697834}, {7.442143846133708, 81.77936866447398},
                {7.418180445296867, 81.80884907779755}, {7.414615113502637, 81.8261037914231},
                {7.413922363311348, 81.77677654843168}
            },
            new String[]{"I.N Wine Store Veppayadi", "Rosni Hotel", "Friends Hotel", "Eco Inn", "Rest House"},
            new String[]{
                "https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=800&q=80",
                "https://images.unsplash.com/photo-1618773928121-c32242e63f39?w=800&q=80",
                "https://images.unsplash.com/photo-1566665797739-1674de7a421a?w=800&q=80",
                "https://images.unsplash.com/photo-1590490360182-c33d57733427?w=800&q=80",
                "https://images.unsplash.com/photo-1520250497591-112f2f40a3f4?w=800&q=80"
            },
            new double[]{4200.0, 4800.0, 7500.0, 3800.0, 2500.0},
            new String[]{"Fresh Catch", "Veg Thali", "Kottu", "Biriyani", "Hoppers", "Rice & Curry", "Dosa", "Fried Rice", "Parotta", "Snacks"},
            new double[]{1900.0, 1100.0, 1000.0, 1600.0, 800.0, 1000.0, 700.0, 900.0, 600.0, 500.0}
        );

        log.info("✅ Successfully seeded 18 towns with unique hotels, foods, banks, ATMs, and police stations!");
    }

    private void seedTownData(String town, double[][] hotelCoords, double[][] facilityCoords,
                              String[] hotelNames, String[] hotelImages, double[] hotelPrices,
                              String[] foodNames, double[] foodPrices) {

        // 1. Add Hotels (5)
        for (int i = 0; i < hotelNames.length; i++) {
            Hotel h = new Hotel();
            h.setName(hotelNames[i]);
            h.setNameTa(hotelNames[i] + " (தங்குமிடம்)");
            h.setNameSi(hotelNames[i] + " (නවාතැන්)");
            
            h.setTown(town);
            h.setDistrict("Ampara");
            h.setAddress(town + " Area " + (i + 1));
            h.setPricePerNight(hotelPrices[i]);
            h.setRating(4.0 + (i * 0.1));

            h.setLatitude(hotelCoords[i][0]);
            h.setLongitude(hotelCoords[i][1]);
            h.setImageUrl(hotelImages[i]);

            h.setDescription("A beautiful stay at " + hotelNames[i] + " in " + town + ".");
            h.setDescriptionTa(town + " பகுதியில் உள்ள " + hotelNames[i] + " ஒரு அழகான தங்குமிடம்.");
            h.setDescriptionSi(town + " ප්‍රදේශයේ පිහිටි " + hotelNames[i] + " ලස්සන නවාතැනකි.");
            
            hotelRepository.save(h);

            hotelRoomRepository.save(new HotelRoom(h, "Standard Room", hotelPrices[i], 2, true, "Wi-Fi, AC", "https://images.unsplash.com/photo-1611892440504-42a792e24d32?w=500&q=80"));
            hotelRoomRepository.save(new HotelRoom(h, "Family Room", hotelPrices[i] + 1500.0, 4, true, "Wi-Fi, AC, Breakfast", "https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=500&q=80"));
        }

        // 2. Add Foods (10)
        for (int j = 0; j < foodNames.length; j++) {
            FoodItem f = new FoodItem(
                    foodNames[j], town, "Local Food", town + " Food Corner",
                    foodPrices[j], "Delicious " + foodNames[j] + " prepared in " + town + ".",
                    null, j % 3 == 0, null
            );
            f.setNameTa(foodNames[j] + " (உணவு)");
            f.setNameSi(foodNames[j] + " (ආහාරය)");
            f.setDescriptionTa(town + "-ல் தயாரிக்கப்பட்ட சுவையான " + foodNames[j] + ".");
            f.setDescriptionSi(town + " හි පිළියෙළ කළ රසවත් " + foodNames[j] + ".");
            f.setImageUrl("https://images.unsplash.com/photo-1546069901-ba9599a7e63c?w=500&q=80");
            foodItemRepository.save(f);
        }

        // 3. Add Facilities
        facilityRepository.save(new Facility(town + " HNB Bank", "BANK", town, "Main Street", facilityCoords[0][0], facilityCoords[0][1], "0112660160", "https://ceylontoday.lk/wp-content/uploads/2022/05/9-16.jpg"));
        facilityRepository.save(new Facility(town + " People's Bank", "BANK", town, "Hospital Road", facilityCoords[1][0], facilityCoords[1][1], "0112481481", "https://ceylontoday.lk/wp-content/uploads/2022/05/9-16.jpg"));
        facilityRepository.save(new Facility(town + " Bank of Ceylon", "BANK", town, "Market Street", facilityCoords[2][0], facilityCoords[2][1], "0112204444", "https://ceylontoday.lk/wp-content/uploads/2022/05/9-16.jpg"));
        facilityRepository.save(new Facility(town + " Sampath Bank", "BANK", town, "Town Center", facilityCoords[3][0], facilityCoords[3][1], "0112358358", "https://ceylontoday.lk/wp-content/uploads/2022/05/9-16.jpg"));

        facilityRepository.save(new Facility(town + " HNB Bank ATM", "ATM", town, "Main Street", facilityCoords[4][0], facilityCoords[4][1], null, "https://www.onlanka.com/wp-content/uploads/2019/02/atm-machine-user.jpg"));
        facilityRepository.save(new Facility(town + " People's Bank ATM", "ATM", town, "Bus Stand", facilityCoords[5][0], facilityCoords[5][1], null, "https://www.onlanka.com/wp-content/uploads/2019/02/atm-machine-user.jpg"));
        facilityRepository.save(new Facility(town + " Sampath Bank ATM", "ATM", town, "Hospital Road", facilityCoords[6][0], facilityCoords[6][1], null, "https://www.onlanka.com/wp-content/uploads/2019/02/atm-machine-user.jpg"));
        facilityRepository.save(new Facility(town + " BOC ATM", "ATM", town, "Market Area", facilityCoords[7][0], facilityCoords[7][1], null, "https://www.onlanka.com/wp-content/uploads/2019/02/atm-machine-user.jpg"));

        facilityRepository.save(new Facility(town + " Base Hospital", "HOSPITAL", town, "Hospital Road", facilityCoords[8][0], facilityCoords[8][1], "+94-672222261", "https://images.unsplash.com/photo-1519494026892-80bbd2d6fd0d?w=500&q=80"));
        facilityRepository.save(new Facility(town + " Bus Stand", "BUS_STATION", town, "Bus Route", facilityCoords[9][0], facilityCoords[9][1], "+94-672220438", "https://www.sundaytimes.lk/260412/uploads/01-19.jpg"));
        facilityRepository.save(new Facility(town + " Post Office", "POST_OFFICE", town, "Post Office Rd", facilityCoords[10][0], facilityCoords[10][1], "0672229252", "https://cdn.lakpura.com/v/1600/c/0/9/c/9/nuwara-eliya-post-office-09c9451b97dd49760b2425920ac8f276.jpg"));
        facilityRepository.save(new Facility(town + " Ceypetco Fuel Station", "FUEL_STATION", town, "Main Highway", facilityCoords[11][0], facilityCoords[11][1], null, "https://ceylontoday.lk/wp-content/uploads/2022/04/21.jpg"));
        facilityRepository.save(new Facility(town + " IOC Fuel Station", "FUEL_STATION", town, "Bypass Road", facilityCoords[12][0], facilityCoords[12][1], null, "https://www.lankaioc.com/wp-content/uploads/2026/05/lanka-ioc-franchising-opportunities.jpg"));

        facilityRepository.save(new Facility(
                town + " Police Station", "POLICE_STATION", town, "Police Station Road",
                facilityCoords[13][0], facilityCoords[13][1], "119",
                "https://www.newswire.lk/wp-content/uploads/2025/01/Dematagoda-Police-station.jpg"
        ));
    }

    private void seedAttractions() {
        if (attractionRepository.count() > 0) return;
        attractionRepository.saveAll(List.of(
                new Attraction("Gal Oya National Park", "Boat safari on Senanayake Samudraya reservoir.", "Ampara", "Wildlife", 7.2167, 81.3667, "May-September", 2, List.of("Boat safari", "Elephant watching", "Bird watching")),
                new Attraction("Kumana National Park", "Renowned for migratory birds, plus leopards, elephants.", "Ampara", "Wildlife", 6.5131, 81.6878, "May-September", 1, List.of("Bird watching", "Jeep safari", "Wildlife photography")),
                new Attraction("Arugam Bay", "World-famous surf beach on the east coast.", "Arugam Bay", "Beach", 6.8404, 81.8368, "April-October", 2, List.of("Surfing", "Beach relaxing", "Seafood dining"))
        ));
    }
}