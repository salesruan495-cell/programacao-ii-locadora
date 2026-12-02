public class ValidacoesLocacao {

    public static void validarDias(int dias) throws RegraNegocioException {
        if (dias <= 0) {
            throw new RegraNegocioException(
                "A quantidade de dias deve ser maior que zero."
            );
        }
    }

    public static void validarDiaria(double diaria) throws RegraNegocioException {
        if (diaria <= 0 || Double.isNaN(diaria) || Double.isInfinite(diaria)) {
            throw new RegraNegocioException(
                "O valor da diária deve ser válido e maior que zero."
            );
        }
    }

    public static void validarEntrada(String entrada, String campo)
            throws RegraNegocioException {

        if (entrada == null || entrada.trim().isEmpty()) {
            throw new RegraNegocioException(
                "O campo " + campo + " não pode estar vazio."
            );
        }
    }

}