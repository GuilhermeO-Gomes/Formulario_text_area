import javax.swing.*;

import TelaFormularioControllers.FormularioControllers;

public class TelaFormulario extends JFrame {
	

	private static final long serialVersionUID = 3814752682085620677L;
	
	JLabel lblTitulo,lblNome, lblIdade, lblTelefone, lblEndereco, lblCpf;
	JTextField txtNome, txtIdade, txtTelefone, txtEndereco, txtCpf;
	JButton btnRegistrar;
	JTextArea txtVisualizador;
	
	public TelaFormulario() {
		setTitle("Formulário");
		setLayout(null);
		setSize(500, 500);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		lblTitulo = new JLabel("Formulário");
		lblTitulo.setBounds(220, 10, 200, 30);
		add(lblTitulo);
		
		lblNome = new JLabel("Nome:");
		lblNome.setBounds(30, 50, 100, 25);
		add(lblNome);
		
		txtNome = new JTextField();
		txtNome.setBounds(75, 50, 350, 25);
		add(txtNome);
		
		lblIdade = new JLabel("Idade:");
		lblIdade.setBounds(30, 90, 100, 25);
		add(lblIdade);
		
		txtIdade = new JTextField();
		txtIdade.setBounds(75, 90, 350, 25);
		add(txtIdade);
		
		lblTelefone = new JLabel("Telefone:");
		lblTelefone.setBounds(13, 130, 100, 25);
		add(lblTelefone);
		
		txtTelefone = new JTextField();
		txtTelefone.setBounds(75, 130, 350, 25);
		add(txtTelefone);
		
		lblEndereco = new JLabel("Endereço:");
		lblEndereco.setBounds(10, 170, 100, 25);
		add(lblEndereco);
		
		txtEndereco = new JTextField();
		txtEndereco.setBounds(75, 170, 350, 25);
		add(txtEndereco);
		
		lblCpf = new JLabel("CPF:");
		lblCpf.setBounds(40, 210, 100, 25);
		add(lblCpf);
		
		txtCpf = new JTextField();
		txtCpf.setBounds(75, 210, 350, 25);
		add(txtCpf);
		
		btnRegistrar = new JButton("Cadastrar");
		btnRegistrar.setBounds(75, 250, 350, 25);
		add(btnRegistrar);
		
		txtVisualizador = new JTextArea();
		txtVisualizador.setBounds(75, 290, 350, 100);
		add(txtVisualizador);
		
		
	
		FormularioControllers controller = new FormularioControllers(txtNome, txtIdade, txtTelefone, txtEndereco, txtCpf, txtVisualizador);
		btnRegistrar.addActionListener(controller.cadastrar());
}


		public static void main(String[] args) {

		     // Cria um objeto da tela
		     TelaFormulario tela = new TelaFormulario();

		     // Torna a janela visível
		     tela.setVisible(true);
		 
	
	
	}}

