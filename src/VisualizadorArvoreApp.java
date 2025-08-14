import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class VisualizadorArvoreApp extends Application {


    private Tree arvorePrincipal = new Tree();
    private Tree arvoreExibida = arvorePrincipal;

    private Pane painelDesenho = new Pane();
    private Node noDestacado = null;

    private static final double RAIO_NO = 20;
    private static final double ESPACO_VERTICAL = 60;

    private Label labelResultado = new Label("Resultado:");

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        root.setCenter(painelDesenho);


        TextField inputField = new TextField();
        inputField.setPromptText("Digite um número");
        Button btnInserir = new Button("Inserir");
        Button btnBuscar = new Button("Buscar");
        HBox painelControles = new HBox(10, new Label("Valor:"), inputField, btnInserir, btnBuscar);
        painelControles.setPadding(new Insets(10));
        painelControles.setAlignment(Pos.CENTER);
        root.setTop(painelControles);


        VBox painelAcoes = new VBox(10);
        painelAcoes.setPadding(new Insets(10));
        painelAcoes.setAlignment(Pos.TOP_LEFT);

        Button btnAltura = new Button("Altura do Nó");
        Button btnNivel = new Button("Nível do Nó");
        Button btnGrau = new Button("Grau do Nó");

        Button btnGetSubarvore = new Button("Mostrar Subárvore");
        Button btnMostrarCompleta = new Button("Mostrar Árvore Completa");

        Button btnGrauMax = new Button("Grau Máximo da Árvore");
        Button btnEstrita = new Button("É Estritamente Binária?");
        Button btnLimpar = new Button("Limpar Árvore");

        labelResultado.setFont(new Font("Arial", 16));

        painelAcoes.getChildren().addAll(
                new Label("Ações (usa o valor digitado):"),
                btnAltura, btnNivel, btnGrau, btnGetSubarvore,
                new Label("Ações Gerais:"),
                btnMostrarCompleta, btnGrauMax, btnEstrita, btnLimpar,
                labelResultado
        );
        root.setRight(painelAcoes);


        btnInserir.setOnAction(e -> handleAction(() -> {
            int valor = Integer.parseInt(inputField.getText());
            arvorePrincipal.inserir(valor);
            arvoreExibida = arvorePrincipal;
            noDestacado = null;
            labelResultado.setText("Resultado: Inserido " + valor);
            desenharArvore();
            inputField.clear();
        }));

        btnBuscar.setOnAction(e -> handleAction(() -> {
            int valor = Integer.parseInt(inputField.getText());
            noDestacado = arvoreExibida.buscar(valor);
            if(noDestacado != null) {
                labelResultado.setText("Resultado: Nó " + valor + " encontrado!");
            } else {
                labelResultado.setText("Resultado: Nó " + valor + " não encontrado.");
            }
            desenharArvore();
            inputField.clear();
        }));

        btnAltura.setOnAction(e -> handleAction(() -> {
            int valor = Integer.parseInt(inputField.getText());
            Node no = arvoreExibida.buscar(valor);
            if (no != null) {
                int altura = arvoreExibida.getAltura(no);
                labelResultado.setText("Altura do nó " + valor + ": " + altura);
            } else {
                labelResultado.setText("Nó " + valor + " não encontrado.");
            }
        }));

        btnNivel.setOnAction(e -> handleAction(() -> {
            int valor = Integer.parseInt(inputField.getText());
            Node no = arvoreExibida.buscar(valor);
            if (no != null) {
                int nivel = arvoreExibida.getNivel(no);
                labelResultado.setText("Nível do nó " + valor + ": " + nivel);
            } else {
                labelResultado.setText("Nó " + valor + " não encontrado.");
            }
        }));

        btnGrau.setOnAction(e -> handleAction(() -> {
            int valor = Integer.parseInt(inputField.getText());
            Node no = arvoreExibida.buscar(valor);
            if (no != null) {
                int grau = arvoreExibida.getGrau(no);
                labelResultado.setText("Grau do nó " + valor + ": " + grau);
            } else {
                labelResultado.setText("Nó " + valor + " não encontrado.");
            }
        }));


        btnGetSubarvore.setOnAction(e -> handleAction(() -> {
            int valor = Integer.parseInt(inputField.getText());
            Node no = arvorePrincipal.buscar(valor);
            if (no != null) {
                arvoreExibida = arvorePrincipal.getSubArvore(no);
                noDestacado = null;
                labelResultado.setText("Exibindo subárvore a partir de " + valor);
                desenharArvore();
            } else {
                labelResultado.setText("Nó " + valor + " não encontrado.");
            }
        }));


        btnMostrarCompleta.setOnAction(e -> {
            arvoreExibida = arvorePrincipal;
            noDestacado = null;
            labelResultado.setText("Exibindo árvore completa.");
            desenharArvore();

        });

        btnGrauMax.setOnAction(e -> {
            int grauMax = arvoreExibida.getGrauMaximo();
            labelResultado.setText("Grau máximo da árvore: " + grauMax);
        });

        btnEstrita.setOnAction(e -> {
            boolean estrita = arvoreExibida.isEstritamenteBinaria();
            labelResultado.setText("É estritamente binária? " + (estrita ? "Sim" : "Não"));
        });


        btnLimpar.setOnAction(e -> {
            arvorePrincipal = new Tree();
            arvoreExibida = arvorePrincipal;
            noDestacado = null;
            labelResultado.setText("Resultado: Árvore limpa.");
            desenharArvore();
        });

        Scene scene = new Scene(root, 1200, 800);
        primaryStage.setTitle("Visualizador de Árvore Binária Completo");
        primaryStage.setScene(scene);
        primaryStage.show();

        root.widthProperty().addListener((obs, oldVal, newVal) -> desenharArvore());
        root.heightProperty().addListener((obs, oldVal, newVal) -> desenharArvore());
    }

    private void handleAction(Runnable action) {
        try {
            action.run();
        } catch (NumberFormatException ex) {
            labelResultado.setText("Erro: Entrada inválida. Digite um número.");
            System.out.println("Entrada inválida.");
        }
    }

    private void desenharArvore() {
        painelDesenho.getChildren().clear();
        if (arvoreExibida != null && arvoreExibida.root != null) {
            desenharNo(arvoreExibida.root, painelDesenho.getWidth() / 2, 40, painelDesenho.getWidth() / 4);
        }
    }

    private void desenharNo(Node no, double x, double y, double hGap) {
        if (no.left != null) {
            double filhoX = x - hGap;
            double filhoY = y + ESPACO_VERTICAL;
            painelDesenho.getChildren().add(new Line(x, y, filhoX, filhoY));
            desenharNo(no.left, filhoX, filhoY, hGap / 2);
        }

        if (no.right != null) {
            double filhoX = x + hGap;
            double filhoY = y + ESPACO_VERTICAL;
            painelDesenho.getChildren().add(new Line(x, y, filhoX, filhoY));
            desenharNo(no.right, filhoX, filhoY, hGap / 2);
        }

        Circle circulo = new Circle(x, y, RAIO_NO);
        if (no == noDestacado) {
            circulo.setFill(Color.LIGHTGREEN);
            circulo.setStroke(Color.DARKGREEN);
        } else {
            circulo.setFill(Color.LIGHTBLUE);
            circulo.setStroke(Color.BLUE);
        }
        circulo.setStrokeWidth(2);

        Text texto = new Text(String.valueOf(no.value));
        texto.xProperty().bind(circulo.centerXProperty().subtract(texto.getLayoutBounds().getWidth() / 2));
        texto.yProperty().bind(circulo.centerYProperty().add(texto.getLayoutBounds().getHeight() / 4));

        painelDesenho.getChildren().addAll(circulo, texto);
    }

    public static void main(String[] args) {
        launch(args);
    }
}