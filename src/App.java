import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.control.*;
import javafx.scene.text.*;
import javafx.stage.Stage;
import java.util.Optional;

public class App extends Application{
    private Label title = new Label("Gestion et Operations sur une Pile ");
    private Button demarrer = new Button("Demarrer");
    private VBox titre_plus_demarrer = new VBox(40);

    public static void afficherErreur(String message){
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle("Capacite invalide");
        a.setHeaderText(null);
        a.setContentText(message);
        a.showAndWait();
    }

    public static void afficherMessage(String message){
        Alert b = new Alert(Alert.AlertType.INFORMATION);
        b.setTitle("Capacite valide");
        b.setHeaderText(null);
        b.setContentText(message);
        b.showAndWait();
    }

    private Integer demanderCapacite(){
        while (true) {
            TextInputDialog dialog = new TextInputDialog("6");
            dialog.setTitle("Capacite de la pile");
            dialog.setHeaderText("Creation de la pile !");
            dialog.setContentText("Entrez la capacite de la pile (entre 1 et 10)");

            Optional<String> reponse = dialog.showAndWait();
            
            if(!reponse.isPresent()){
                return null;
            }
            try{
                int capacite = Integer.parseInt(reponse.get().trim());
                if (capacite >= 1 && capacite <= 10){
                    return capacite;
                }
                afficherErreur("La capacite doit etre comprise entre 1 et 10");
            }catch(NumberFormatException ex){
                afficherErreur("Veuillez entrer un nombre entier ");
            }
        }
    }

    
    @Override 
    public void start(Stage stage) {
        title.setFont(Font.font(24));
        title.setStyle("-fx-text-color: black; -fx-font-weight: bold;");

        demarrer.setFont(Font.font(16));
        demarrer.setMinHeight(40);
        demarrer.setMinWidth(160);
        demarrer.setStyle("-fx-text-fill: white; -fx-background-color: blue; -fx-border-radius: 10; -fx-padding: 10; -fx-font-size: 16;");

        demarrer.setOnAction(e -> {
            Integer capacite = demanderCapacite();
            if (capacite != null){
                new FenetrePile(new Pile(capacite)).afficher();
                stage.close();
            }
        });

        titre_plus_demarrer.getChildren().addAll(title, demarrer);
        titre_plus_demarrer.setAlignment(Pos.CENTER);
        titre_plus_demarrer.setStyle("-fx-background-color: rgba(17, 208, 238, 0.88);");

        
        Scene scene = new Scene(titre_plus_demarrer, 800, 660);
        stage.setScene(scene);
        stage.setTitle("Pile");
        stage.show();

    }

    public static void main(String[] args){
        launch(args);
    }
}