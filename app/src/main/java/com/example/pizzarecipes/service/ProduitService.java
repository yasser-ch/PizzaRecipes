package com.example.pizzarecipes.service;

import com.example.pizzarecipes.R;
import com.example.pizzarecipes.classes.Produit;
import com.example.pizzarecipes.dao.IDao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProduitService implements IDao<Produit> {

    private static ProduitService INSTANCE;
    private final List<Produit> catalogue = new ArrayList<>();

    private ProduitService() { seed(); }

    public static ProduitService getInstance() {
        if (INSTANCE == null) INSTANCE = new ProduitService();
        return INSTANCE;
    }

    private void seed() {
        catalogue.add(new Produit(
                "Poulet Barbecue Doré", 14.90,
                R.drawable.pizza1, "35 min",
                "- 2 blancs de poulet\n- Sauce barbecue maison\n- Mozzarella di Bufala\n- Oignons rouges\n- Coriandre fraîche",
                "Une pizza généreuse au poulet grillé nappé de sauce barbecue fumée, relevée d'oignons caramélisés et de mozzarella fondante.",
                "ÉTAPE 1 : Mariner le poulet 30 min dans la sauce barbecue.\nÉTAPE 2 : Griller le poulet puis le trancher.\nÉTAPE 3 : Étaler la pâte et garnir.\nÉTAPE 4 : Cuire 12 min à 220°C."));

        catalogue.add(new Produit(
                "Florentine aux Épinards", 13.50,
                R.drawable.pizza2, "25 min",
                "- Sauce Alfredo maison\n- Épinards frais\n- Tomates cerises\n- Parmesan 24 mois\n- Ail confit",
                "Une pizza végétarienne crémeuse aux épinards frais, sauce Alfredo onctueuse et parmesan affiné.",
                "ÉTAPE 1 : Préparer la sauce Alfredo.\nÉTAPE 2 : Faire revenir les épinards à l'ail.\nÉTAPE 3 : Garnir la pâte et ajouter le parmesan.\nÉTAPE 4 : Cuire 10 min à 230°C."));

        catalogue.add(new Produit(
                "Truffe Noire & Champignons", 22.00,
                R.drawable.pizza3, "30 min",
                "- Crème de truffe noire\n- Champignons de Paris\n- Shiitake\n- Gruyère affiné\n- Huile de truffe",
                "La pizza du prestige : champignons sauvages, crème de truffe noire et huile de truffe pour une expérience unique.",
                "ÉTAPE 1 : Faire revenir les champignons au beurre.\nÉTAPE 2 : Étaler la crème de truffe.\nÉTAPE 3 : Garnir et enfourner 12 min.\nÉTAPE 4 : Finir avec l'huile de truffe."));

        catalogue.add(new Produit(
                "Prosciutto e Rucola", 16.90,
                R.drawable.pizza4, "20 min",
                "- Jambon Prosciutto di Parma\n- Roquette fraîche\n- Tomates San Marzano\n- Burrata crémeuse\n- Basilic frais",
                "La classique italienne par excellence : prosciutto délicat, burrata crémeuse et roquette poivrée.",
                "ÉTAPE 1 : Garnir la pâte de sauce tomate San Marzano.\nÉTAPE 2 : Cuire 10 min à 240°C.\nÉTAPE 3 : Ajouter prosciutto, burrata et roquette après cuisson."));

        catalogue.add(new Produit(
                "Fruits de Mer Royale", 19.90,
                R.drawable.pizza5, "40 min",
                "- Crevettes royales\n- Calamars\n- Moules décortiquées\n- Sauce bisque de homard\n- Citron confit",
                "Une pizza maritime d'exception avec fruits de mer frais sur une sauce bisque de homard maison.",
                "ÉTAPE 1 : Préparer la bisque de homard.\nÉTAPE 2 : Poêler les fruits de mer.\nÉTAPE 3 : Garnir et cuire 15 min à 220°C.\nÉTAPE 4 : Finir avec zeste de citron."));

        catalogue.add(new Produit(
                "Quattro Formaggi Prestige", 17.50,
                R.drawable.pizza6, "25 min",
                "- Mozzarella di Bufala\n- Gorgonzola DOP\n- Parmesan 36 mois\n- Fontina valdôtaine\n- Miel de châtaignier",
                "L'alliance de quatre fromages italiens d'exception, relevée d'un filet de miel de châtaignier.",
                "ÉTAPE 1 : Étaler une fine couche d'huile d'olive.\nÉTAPE 2 : Disposer les quatre fromages.\nÉTAPE 3 : Cuire 10 min à 240°C.\nÉTAPE 4 : Finir avec le miel."));

        catalogue.add(new Produit(
                "Végétarienne du Jardin", 12.90,
                R.drawable.pizza7, "30 min",
                "- Courgettes grillées\n- Poivrons multicolores\n- Aubergines\n- Tomates cerises\n- Herbes de Provence",
                "Un jardin de légumes grillés sur une base de sauce tomate fraîche et mozzarella fondante.",
                "ÉTAPE 1 : Griller les légumes au four.\nÉTAPE 2 : Garnir la pâte de sauce tomate.\nÉTAPE 3 : Disposer les légumes et cuire 12 min."));

        catalogue.add(new Produit(
                "Chorizo Picante", 15.90,
                R.drawable.pizza8, "25 min",
                "- Chorizo ibérique\n- Poivrons rouges rôtis\n- Mozzarella fumée\n- Piments doux\n- Paprika fumé",
                "La pizza épicée du chef : chorizo ibérique croustillant et mozzarella fumée sur une base relevée.",
                "ÉTAPE 1 : Rôtir les poivrons.\nÉTAPE 2 : Étaler la sauce épicée.\nÉTAPE 3 : Garnir de chorizo et mozzarella.\nÉTAPE 4 : Cuire 12 min à 230°C."));

        catalogue.add(new Produit(
                "Saumon & Crème Citronnée", 18.90,
                R.drawable.pizza9, "30 min",
                "- Saumon fumé Label Rouge\n- Crème fraîche au citron\n- Câpres\n- Aneth frais\n- Oignons rouges",
                "Une pizza nordique raffinée : saumon fumé généreux sur crème citronnée, câpres et aneth.",
                "ÉTAPE 1 : Préparer la crème au citron.\nÉTAPE 2 : Cuire la pâte seule 8 min.\nÉTAPE 3 : Garnir après cuisson avec saumon et câpres."));

        catalogue.add(new Produit(
                "Margherita d'Or", 11.90,
                R.drawable.pizza10, "20 min",
                "- Tomates San Marzano DOP\n- Mozzarella di Bufala\n- Basilic frais Grand Vert\n- Huile d'olive extra vierge\n- Fleur de sel",
                "La reine des pizzas dans sa version la plus pure : tomates San Marzano, bufala et basilic frais.",
                "ÉTAPE 1 : Écraser les tomates San Marzano à la main.\nÉTAPE 2 : Étaler sur la pâte fine.\nÉTAPE 3 : Ajouter la bufala et cuire 9 min à 250°C.\nÉTAPE 4 : Finir avec basilic et huile d'olive."));
    }

    @Override
    public Produit create(Produit p) { catalogue.add(p); return p; }

    @Override
    public Produit update(Produit p) {
        for (int i = 0; i < catalogue.size(); i++) {
            if (catalogue.get(i).getId() == p.getId()) {
                catalogue.set(i, p);
                return p;
            }
        }
        return null;
    }

    @Override
    public boolean delete(long id) {
        return catalogue.removeIf(x -> x.getId() == id);
    }

    @Override
    public Produit findById(long id) {
        for (Produit p : catalogue) if (p.getId() == id) return p;
        return null;
    }

    @Override
    public List<Produit> findAll() {
        return Collections.unmodifiableList(catalogue);
    }
}