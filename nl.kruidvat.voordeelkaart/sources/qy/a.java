package qy;

import java.text.StringCharacterIterator;
import java.util.Map;

/* JADX INFO: compiled from: MapSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
class a {
    private static String a(char c11) {
        return (c11 == '\n' || c11 == '\r') ? "" : c11 != '\"' ? c11 != '<' ? c11 != '&' ? c11 != '\'' ? String.valueOf(c11) : "&#39;" : "&amp;" : "&lt;" : "&quot;";
    }

    private static String b(String str) {
        StringBuilder sb2 = new StringBuilder();
        StringCharacterIterator stringCharacterIterator = new StringCharacterIterator(str);
        for (char cCurrent = stringCharacterIterator.current(); cCurrent != 65535; cCurrent = stringCharacterIterator.next()) {
            sb2.append(a(cCurrent));
        }
        return sb2.toString();
    }

    public static String c(Map<String, Object> map) {
        String str = "<additionalParameters>";
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            str = str + d(entry.getValue(), entry.getKey());
        }
        return str + "</additionalParameters>";
    }

    private static String d(Object obj, String str) {
        return "<param name=\"" + b(str) + "\" value=\"" + b(obj instanceof String ? (String) obj : obj instanceof Integer ? String.valueOf((Integer) obj) : obj instanceof Float ? String.valueOf((Float) obj) : obj instanceof Double ? String.valueOf((Double) obj) : obj instanceof Long ? String.valueOf((Long) obj) : obj instanceof Byte ? String.valueOf(Integer.valueOf(((Byte) obj).byteValue())) : obj instanceof Character ? String.valueOf(Integer.valueOf(((Character) obj).charValue())) : obj instanceof Short ? String.valueOf((Short) obj) : obj instanceof Boolean ? ((Boolean) obj).booleanValue() ? "true" : "false" : obj.toString()) + "\"/>";
    }
}
