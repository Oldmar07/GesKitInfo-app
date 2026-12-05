package ao.co.isptec.aplm.geskitinfo.ui.navigation

enum class Screen(val code: String, val title: String, val tag: String) {
    AUTH("01", "Autenticação", "01 · Autenticação"),
    REGISTER("02", "Registo", "02 · Registo"),
    HOME("03", "Página Inicial", "03 · Página Inicial"),
    HISTORY("04", "Histórico de Pedidos", "04 · Histórico de pedidos"),
    CREATE_REQUEST("05", "Registar Pedido (DTI)", "05 · Registar pedido (DTI)"),
    REQUEST_CODE("06", "Código do Pedido", "06 · Código do pedido"),
    CONFIRM_PICKUP("07", "Confirmar Levantamento", "07 · Confirmar levantamento"),
    RECEIPT("08", "Comprovativo", "08 · Comprovativo"),
    RETURN_EQUIPMENT("09", "Devolver Equipamento", "09 · Devolver equipamento"),
    RECEIVE_RETURN("10", "Receber Devolução (DTI)", "10 · Receber devolução (DTI)"),
    TRANSFER_RESPONSIBILITY("11", "Repassar Pedido", "11 · Repassar pedido"),
    LOCATIONS("12", "Locais e Lembretes", "12 · Locais e lembretes")
}

enum class BottomTab(val title: String) {
    HOME("Início"),
    PEDIDOS("Pedidos"),
    LOCAIS("Locais"),
    PERFIL("Perfil")
}
