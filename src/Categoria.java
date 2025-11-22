public enum Categoria {
    AUDIO,
    VIDEO,
    COMPUTACION,
    LINEA_BLANCA,
    OTROS;

    public static Categoria fromOpcion(int opcion) {
        switch (opcion) {
            case 1:
                return AUDIO;
            case 2:
                return VIDEO;
            case 3:
                return COMPUTACION;
            case 4:
                return LINEA_BLANCA;
            default:
                return OTROS;
        }
    }

    @Override
    public String toString() {
        switch (this) {
            case AUDIO:
                return "Audio";
            case VIDEO:
                return "Video";
            case COMPUTACION:
                return "Computacion";
            case LINEA_BLANCA:
                return "Linea Blanca";
            case OTROS:
            default:
                return "Otros";
        }
    }
}
