package TelaFormularioControllers;
import java.awt.event.ActionEvent;
import javax.swing.*;
import java.awt.event.ActionListener;

class Pessoa {
	private String nome;
	private int idade;
	private String telefone;
	private String endereco;
	private String CPF;
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getIdade() {
		return idade;
	}
	public void setIdade(int idade) {
		this.idade = idade;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	public String getEndereco() {
		return endereco;
	}
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
	public String getCPF() {
		return CPF;
	}
	//Se der erro no campo cpf, o erro estará aqui
	public void setCPF(String cPF) {
		CPF = cPF;
	}
}

public class FormularioControllers {
	//  txtNome, txtIdade, txtTelefone, txtEndereco, txtCpf;
	private JTextField txtNome;
	private JTextField txtIdade;
	private JTextField txtTelefone;
	private JTextField txtEndereco;
	private JTextField txtCpf;
	private JTextArea txtVisualizador;
	
	public FormularioControllers(JTextField txtNome, JTextField txtIdade, JTextField txtTelefone, JTextField txtEndereco, JTextField txtCpf, JTextArea txtVisualizador) {
		this.txtNome = txtNome;
		this.txtIdade = txtIdade;
		this.txtTelefone = txtTelefone;
		this.txtEndereco = txtEndereco;
		this.txtCpf = txtCpf;
		this.setTxtVisualizador(txtVisualizador);
		
	}
	
	public void limparInputs() {
		txtNome.setText("");
		txtIdade.setText("");
		txtTelefone.setText("");
		txtEndereco.setText("");
		txtCpf.setText("");
	}
	
	public ActionListener cadastrar() {
		return new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				Pessoa cliente = new Pessoa();
				String nome = txtNome.getText();
				String idade_texto = txtIdade.getText();
				String telefone = txtTelefone.getText();
				String endereco = txtEndereco.getText();
				String cpf = txtCpf.getText();
				
				if (nome.trim().isEmpty() ||idade_texto.trim().isEmpty() || telefone.trim().isEmpty() || endereco.trim().isEmpty() || cpf.trim().isEmpty() ) {
					JOptionPane.showMessageDialog(null, "Erro: Preencha todos os campos.");
					limparInputs();
					return;
				} else {
					cliente.setNome(nome);
					cliente.setTelefone(telefone);
					cliente.setEndereco(endereco);
					cliente.setCPF(cpf);
				}
				
				int idade = Integer.parseInt(idade_texto);
				if (idade <= 0) {
					JOptionPane.showMessageDialog(null, "Erro: Insira uma idade válida.");
					limparInputs();
					return;
				} else {
					cliente.setIdade(idade);
				}
				txtVisualizador.setText("Nome: " + cliente.getNome() + "\nIdade:" + cliente.getIdade() + "\nTelefone: " + cliente.getTelefone() + "\nEndereço: " + cliente.getEndereco() + "\nCPF: " + cliente.getCPF());
				
			}
	
	};
	
	
	
}

	public JTextArea getTxtVisualizador() {
		return txtVisualizador;
	}

	public void setTxtVisualizador(JTextArea txtVisualizador) {
		this.txtVisualizador = txtVisualizador;
	}}
