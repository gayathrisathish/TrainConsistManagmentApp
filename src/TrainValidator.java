import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class TrainValidator {
    private static final String TRAIN_ID_PATTERN = "TRN-\\d{4}";
    private static final String CARGO_CODE_PATTERN = "PET-[A-Z]{2}";
    
    private static final Pattern trainIdPattern = Pattern.compile(TRAIN_ID_PATTERN);
    private static final Pattern cargoCodePattern = Pattern.compile(CARGO_CODE_PATTERN);
    
    public static boolean validateTrainId(String trainId) {
        Matcher matcher = trainIdPattern.matcher(trainId);
        return matcher.matches();
    }
    
    public static boolean validateCargoCode(String cargoCode) {
        Matcher matcher = cargoCodePattern.matcher(cargoCode);
        return matcher.matches();
    }
    
    public static String getTrainIdPattern() {
        return TRAIN_ID_PATTERN;
    }
    
    public static String getCargoCodePattern() {
        return CARGO_CODE_PATTERN;
    }
}
