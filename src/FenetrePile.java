import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class FenetrePile {
    private Pile pile;
    private static final String STYLE_VIDE = "-fx-border-color: black; -fx-border-width: 2px; -fx-border-radius: 6; -fx-background-radius: 6; -fx-background-color: white; -fx-font-size: 20px;";
    private static final String STYLE_PLEINE = "-fx-border-color: black; -fx-border-width: 2px; -fx-border-radius: 6; -fx-background-radius: 6; -fx-background-color: #BFDBFE; -fx-font-weight: bold; -fx-font-size: 20px;";

    private VBox racine = new VBox(20);
    private HBox entete = new HBox(60);
    private Label titre = new Label("Pile");
    private Label compteur = new Label();
    private Label etatPile = new Label("");
     
    private HBox centre = new HBox(40);
    
    private VBox colonnePile = new VBox(6);
    private Label haut = new Label("Sommet");
    private VBox zonePile = new VBox(4);
    private Label[] cases;
    private Label bas = new Label("bases");

    private VBox colonneOperations = new VBox(12);
    
    private HBox ligneEntiers = new HBox(6);
    private VBox blocEntier1 = new VBox(4);
    private TextField bloc1 = new TextField();
    private Label entier1 = new Label("Entier1");
    private Button depiler1 = new Button("Depiler1");
    private VBox blocEntier2 = new VBox(4);
    private TextField bloc2 = new TextField();
    private Label entier2 = new Label("Entier2");
    private Button depiler2 = new Button("Depiler2");

    private VBox indiceComboBox = new VBox(4);
    private Label decimales = new Label("Chiffres apres la virgule");
    private ComboBox<Integer> choixDecimales = new ComboBox<>();

    private VBox indiceBoutons = new VBox(4);
    private Label operations = new Label("Operations possibles");
    private HBox ligneOp1 = new HBox(10);
    private Button additionner = new Button("Additionner");
    private Button soustraire = new Button("Soustraire");

    private HBox ligneOp2 = new HBox(10);
    private Button multiplier = new Button("Multiplier");
    private Button diviser = new Button("Diviser");

    private Button concatener = new Button("Concatener");

    private Label message = new Label("");

    private HBox barreBas = new HBox(40);
    private VBox groupeEmpile = new VBox(8);
    private Label indiceEmpile = new Label("Valeur a empiler");
    private HBox champBouton1 = new HBox(3);
    private TextField valeurEmpile = new TextField();
    private Button empiler = new Button("Empiler");

    private VBox groupeDepile = new VBox(8);
    private Label valeurDepile = new Label("Nombre d'elements a Depiler");
    private HBox champBouton2 = new HBox(3);
    private TextField nombreDepile = new TextField();
    private Button depiler = new Button("Depiler");

    public FenetrePile(Pile pile){
        this.pile=pile;
    }

    public String formater(String valeur, int decimales){
        try{
            double d = Double.parseDouble(valeur);
            return String.format(java.util.Locale.US, "%." + decimales + "f", d);
        }catch(NumberFormatException ex){
            return valeur; //pas de valeur alors la retourne telle qu'est.
        }
    }

    private void operer (String operation){
        try{
            double a = Double.parseDouble(bloc1.getText().trim().replace(',', '.'));
            double b = Double.parseDouble(bloc2.getText().trim().replace(',', '.'));
            double c;
            if (operation.equals("+")){
                c = a + b;
                bloc1.setText("");
                bloc2.setText("");
            } else if (operation.equals("-")){
                c = a - b;
                bloc1.setText("");
                bloc2.setText("");
            } else if (operation.equals("*")){
                c = a * b;
                bloc1.setText("");
                bloc2.setText("");
            } else {
                if (b == 0){
                    App.afficherErreur("Division par Zero impossible !");
                    return;
                }
                c = a / b;
                bloc1.setText("");
                bloc2.setText("");
            }
            String brut = Double.toString(c);
            pile.empiler(brut);
            message.setText("Le resultat ( " + formater(brut, choixDecimales.getValue()) + " ) a ete empile !");
            rafraichir();
        }catch(NumberFormatException exc){
            App.afficherErreur("Vous devez entrer des nombres entiers.");
        }
    }

    private void mettreAJourBouton(){
        empiler.setDisable(pile.estPleine());
        additionner.setDisable(pile.estPleine());
        multiplier.setDisable(pile.estPleine());
        soustraire.setDisable(pile.estPleine());
        diviser.setDisable(pile.estPleine());
        concatener.setDisable(pile.estPleine());
        depiler.setDisable(pile.estVide());
        depiler1.setDisable(pile.estVide());
        depiler2.setDisable(pile.estVide());
    }

    private void rafraichir(){
        int decimales = choixDecimales.getValue();
        for (int i=0; i < pile.getCapacite(); i++){
            String valeur = pile.getElement(i);
            if (valeur == null){
                cases[i].setText("");
                cases[i].setStyle(STYLE_VIDE);
            } else {
                cases[i].setText(formater(valeur, decimales));
                cases[i].setStyle(STYLE_PLEINE);
            }
        }
        if (pile.estPleine()){
            etatPile.setStyle("-fx-text-fill: red;");
            etatPile.setText("PILE PLEINE");
        } else if (pile.estVide()){
            etatPile.setStyle("-fx-text-fill: orange;");
            etatPile.setText("PILE VIDE");
        } else {
            etatPile.setStyle("-fx-text-fill: green;");
            etatPile.setText("DISPONIBLE");
        }
        compteur.setText("Nombre d'éléments : " + pile.getTaille() + " / " + pile.getCapacite());
        mettreAJourBouton();
    } 

    public void afficher(){
        cases = new Label[pile.getCapacite()];
        for(int i=pile.getCapacite() - 1; i>=0; i--){
            cases[i] = new Label("");
            cases[i].setMinWidth(100);
            cases[i].setMinHeight(34);
            cases[i].setAlignment(Pos.CENTER);
            cases[i].setStyle("-fx-border-color: gray; -fx-border-radius: 4; -fx-background-radius: 4;");
            zonePile.getChildren().add(cases[i]);
        }
        colonnePile.getChildren().addAll(haut, zonePile, bas);
        colonnePile.setAlignment(Pos.TOP_CENTER);

        titre.setFont(Font.font(30));
        titre.setStyle("-fx-font-weight: bold;");
        compteur.setText("Nombre d'element: " + pile.getTaille() + " / " + pile.getCapacite() );
        etatPile.setStyle("-fx-text-fill: orange;");
        etatPile.setText("PILE VIDE");

        entete.getChildren().addAll(titre, compteur, etatPile);

        blocEntier1.getChildren().addAll(entier1, bloc1, depiler1);
        blocEntier2.getChildren().addAll(entier2, bloc2, depiler2);
        ligneEntiers.getChildren().addAll(blocEntier1, blocEntier2);
        ligneEntiers.setAlignment(Pos.CENTER_LEFT);

        choixDecimales.getItems().addAll(0, 1, 2, 3);
        choixDecimales.setValue(2);

        indiceComboBox.getChildren().addAll(decimales, choixDecimales);

        ligneOp1.getChildren().addAll(additionner, soustraire);
        ligneOp2.getChildren().addAll(multiplier, diviser);
        indiceBoutons.getChildren().addAll(operations, ligneOp1, ligneOp2);
        colonneOperations.getChildren().addAll(ligneEntiers, indiceComboBox, indiceBoutons, concatener);
        centre.getChildren().addAll(colonnePile, colonneOperations);
        message.setFont(Font.font(20));
        message.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");

        choixDecimales.setOnAction(e -> rafraichir());
        
        additionner.setOnAction(e -> operer("+"));
        soustraire.setOnAction(e -> operer("-"));
        multiplier.setOnAction(e -> operer("*"));
        diviser.setOnAction(e -> operer("/"));
        concatener.setOnAction(e -> {
            String r = bloc1.getText().trim() + bloc2.getText().trim();
            pile.empiler(r);
            rafraichir();
        });

        valeurEmpile.setPromptText("Ex: 25");
        nombreDepile.setPromptText("Ex:2");
        champBouton1.getChildren().addAll(valeurEmpile, empiler);
        groupeEmpile.getChildren().addAll(indiceEmpile, champBouton1);
        champBouton2.getChildren().addAll(nombreDepile, depiler);
        groupeDepile.getChildren().addAll(valeurDepile, champBouton2);
        barreBas.getChildren().addAll(groupeEmpile, groupeDepile);

        empiler.setOnAction(e ->{
            try{
                int f = Integer.parseInt(valeurEmpile.getText());
                String g = Integer.toString(f);
                pile.empiler(g);
                rafraichir();
                message.setText("");
                valeurEmpile.setText("");
            }catch(NumberFormatException exc){
                App.afficherErreur("Vous devez entrer un nombre entier");
                message.setText("");
                valeurEmpile.setText("");
            }
        });

        depiler.setOnAction(e ->{
            try{
                int f = Integer.parseInt(nombreDepile.getText().trim());
                if (f<1 || f>pile.getTaille()){
                    App.afficherErreur("Vous ne pouvez pas depiler plus d'element que ne contient la pile. Vous ne pouvez depiler d'un coup que " + pile.getTaille() + " elements.");
                    nombreDepile.setText("");
                    rafraichir();
                    message.setText("");
                    nombreDepile.setText("");
                }else{
                pile.depiler(f);
                rafraichir();
                message.setText("");
                nombreDepile.setText("");
                }
            }catch(NumberFormatException exc){
                App.afficherErreur("Vous devez entrer un nombre entier");
                message.setText("");
                nombreDepile.setText("");
            }
        });

        depiler1.setOnAction(e -> {
             if(!pile.estVide()) {
                rafraichir();
                int g = pile.getTaille() - 1;
                bloc1.setText(pile.getElement(g));
                pile.depiler();
                cases[g].setText("");
            } else {
                App.afficherErreur("La pile est vide !");
            }
        });

        depiler1.setOnAction(e -> {
            if(!pile.estVide()) {
                rafraichir();
                int g = pile.getTaille() - 1;
                bloc2.setText(pile.getElement(g));
                pile.depiler();
                cases[g].setText("");
            } else {
                App.afficherErreur("La pile est vide !");
            }
        });

        racine.getChildren().addAll(entete, centre, message, barreBas);
        racine.setAlignment(Pos.CENTER);
        racine.setStyle("-fx-background-color: white; -fx-font-size: 20");
        racine.setPadding(new Insets(20));

        Stage stage = new Stage();
        stage.setScene(new Scene(racine, 800, 660));
        stage.setTitle("Pile");
        stage.show();
        
    }

}

