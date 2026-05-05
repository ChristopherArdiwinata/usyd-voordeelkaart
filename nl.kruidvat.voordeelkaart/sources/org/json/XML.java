package org.json;

import com.adyen.checkout.components.core.Address;
import java.io.Reader;
import java.io.StringReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class XML {
    public static final String NULL_ATTR = "xsi:nil";
    public static final String TYPE_ATTR = "xsi:type";
    public static final Character AMP = '&';
    public static final Character APOS = '\'';
    public static final Character BANG = '!';
    public static final Character EQ = '=';
    public static final Character GT = '>';
    public static final Character LT = '<';
    public static final Character QUEST = '?';
    public static final Character QUOT = '\"';
    public static final Character SLASH = '/';

    private static Iterable<Integer> codePointIterator(final String str) {
        return new Iterable<Integer>() { // from class: org.json.XML.1
            @Override // java.lang.Iterable
            public Iterator<Integer> iterator() {
                return new Iterator<Integer>() { // from class: org.json.XML.1.1
                    private int length;
                    private int nextIndex = 0;

                    {
                        this.length = str.length();
                    }

                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return this.nextIndex < this.length;
                    }

                    @Override // java.util.Iterator
                    public void remove() {
                        throw new UnsupportedOperationException();
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // java.util.Iterator
                    public Integer next() {
                        int iCodePointAt = str.codePointAt(this.nextIndex);
                        this.nextIndex += Character.charCount(iCodePointAt);
                        return Integer.valueOf(iCodePointAt);
                    }
                };
            }
        };
    }

    public static String escape(String str) {
        StringBuilder sb2 = new StringBuilder(str.length());
        Iterator<Integer> it = codePointIterator(str).iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue == 34) {
                sb2.append("&quot;");
            } else if (iIntValue == 60) {
                sb2.append("&lt;");
            } else if (iIntValue == 62) {
                sb2.append("&gt;");
            } else if (iIntValue == 38) {
                sb2.append("&amp;");
            } else if (iIntValue == 39) {
                sb2.append("&apos;");
            } else if (mustEscape(iIntValue)) {
                sb2.append("&#x");
                sb2.append(Integer.toHexString(iIntValue));
                sb2.append(';');
            } else {
                sb2.appendCodePoint(iIntValue);
            }
        }
        return sb2.toString();
    }

    private static final String indent(int i11) {
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append(' ');
        }
        return sb2.toString();
    }

    private static boolean isDecimalNotation(String str) {
        return str.indexOf(46) > -1 || str.indexOf(101) > -1 || str.indexOf(69) > -1 || "-0".equals(str);
    }

    private static boolean isStringAllWhiteSpace(String str) {
        for (int i11 = 0; i11 < str.length(); i11++) {
            if (!Character.isWhitespace(str.charAt(i11))) {
                return false;
            }
        }
        return true;
    }

    private static boolean mustEscape(int i11) {
        if (Character.isISOControl(i11) && i11 != 9 && i11 != 10 && i11 != 13) {
            return true;
        }
        if (i11 >= 32 && i11 <= 55295) {
            return false;
        }
        if (i11 < 57344 || i11 > 65533) {
            return i11 < 65536 || i11 > 1114111;
        }
        return false;
    }

    public static void noSpace(String str) throws JSONException {
        int length = str.length();
        if (length == 0) {
            throw new JSONException("Empty string.");
        }
        for (int i11 = 0; i11 < length; i11++) {
            if (Character.isWhitespace(str.charAt(i11))) {
                throw new JSONException("'" + str + "' contains a space character.");
            }
        }
    }

    private static boolean parse(XMLTokener xMLTokener, JSONObject jSONObject, String str, XMLParserConfiguration xMLParserConfiguration, int i11) throws JSONException {
        Object objNextToken = xMLTokener.nextToken();
        int i12 = 1;
        if (objNextToken == BANG) {
            char next = xMLTokener.next();
            if (next == '-') {
                if (xMLTokener.next() == '-') {
                    xMLTokener.skipPast("-->");
                    return false;
                }
                xMLTokener.back();
            } else if (next == '[') {
                if (!"CDATA".equals(xMLTokener.nextToken()) || xMLTokener.next() != '[') {
                    throw xMLTokener.syntaxError("Expected 'CDATA['");
                }
                String strNextCDATA = xMLTokener.nextCDATA();
                if (strNextCDATA.length() > 0) {
                    jSONObject.accumulate(xMLParserConfiguration.getcDataTagName(), strNextCDATA);
                }
                return false;
            }
            do {
                Object objNextMeta = xMLTokener.nextMeta();
                if (objNextMeta == null) {
                    throw xMLTokener.syntaxError("Missing '>' after '<!'.");
                }
                if (objNextMeta == LT) {
                    i12++;
                } else if (objNextMeta == GT) {
                    i12--;
                }
            } while (i12 > 0);
            return false;
        }
        if (objNextToken == QUEST) {
            xMLTokener.skipPast("?>");
            return false;
        }
        if (objNextToken == SLASH) {
            Object objNextToken2 = xMLTokener.nextToken();
            if (str == null) {
                throw xMLTokener.syntaxError("Mismatched close tag " + objNextToken2);
            }
            if (objNextToken2.equals(str)) {
                if (xMLTokener.nextToken() == GT) {
                    return true;
                }
                throw xMLTokener.syntaxError("Misshaped close tag");
            }
            throw xMLTokener.syntaxError("Mismatched " + str + " and " + objNextToken2);
        }
        if (objNextToken instanceof Character) {
            throw xMLTokener.syntaxError("Misshaped tag");
        }
        String str2 = (String) objNextToken;
        JSONObject jSONObject2 = new JSONObject();
        boolean z11 = false;
        Object objNextToken3 = null;
        XMLXsiTypeConverter<?> xMLXsiTypeConverter = null;
        while (true) {
            if (objNextToken3 == null) {
                objNextToken3 = xMLTokener.nextToken();
            }
            if (objNextToken3 instanceof String) {
                String str3 = (String) objNextToken3;
                Object objNextToken4 = xMLTokener.nextToken();
                if (objNextToken4 == EQ) {
                    Object objNextToken5 = xMLTokener.nextToken();
                    if (!(objNextToken5 instanceof String)) {
                        throw xMLTokener.syntaxError("Missing value");
                    }
                    if (xMLParserConfiguration.isConvertNilAttributeToNull() && NULL_ATTR.equals(str3) && Boolean.parseBoolean((String) objNextToken5)) {
                        z11 = true;
                    } else if (xMLParserConfiguration.getXsiTypeMap() != null && !xMLParserConfiguration.getXsiTypeMap().isEmpty() && TYPE_ATTR.equals(str3)) {
                        xMLXsiTypeConverter = xMLParserConfiguration.getXsiTypeMap().get(objNextToken5);
                    } else if (!z11) {
                        String str4 = (String) objNextToken5;
                        Object objStringToValue = str4;
                        if (!xMLParserConfiguration.isKeepStrings()) {
                            objStringToValue = stringToValue(str4);
                        }
                        jSONObject2.accumulate(str3, objStringToValue);
                    }
                    objNextToken3 = null;
                } else {
                    jSONObject2.accumulate(str3, "");
                    objNextToken3 = objNextToken4;
                }
            } else {
                if (objNextToken3 == SLASH) {
                    if (xMLTokener.nextToken() != GT) {
                        throw xMLTokener.syntaxError("Misshaped tag");
                    }
                    if (xMLParserConfiguration.getForceList().contains(str2)) {
                        if (z11) {
                            jSONObject.append(str2, JSONObject.NULL);
                        } else if (jSONObject2.length() > 0) {
                            jSONObject.append(str2, jSONObject2);
                        } else {
                            jSONObject.put(str2, new JSONArray());
                        }
                    } else if (z11) {
                        jSONObject.accumulate(str2, JSONObject.NULL);
                    } else if (jSONObject2.length() > 0) {
                        jSONObject.accumulate(str2, jSONObject2);
                    } else {
                        jSONObject.accumulate(str2, "");
                    }
                    return false;
                }
                if (objNextToken3 != GT) {
                    throw xMLTokener.syntaxError("Misshaped tag");
                }
                while (true) {
                    Object objNextContent = xMLTokener.nextContent();
                    if (objNextContent == null) {
                        if (str2 == null) {
                            return false;
                        }
                        throw xMLTokener.syntaxError("Unclosed tag " + str2);
                    }
                    if (objNextContent instanceof String) {
                        String str5 = (String) objNextContent;
                        if (str5.length() > 0) {
                            if (xMLXsiTypeConverter != null) {
                                jSONObject2.accumulate(xMLParserConfiguration.getcDataTagName(), stringToValue(str5, xMLXsiTypeConverter));
                            } else {
                                String str6 = xMLParserConfiguration.getcDataTagName();
                                Object objStringToValue2 = str5;
                                if (!xMLParserConfiguration.isKeepStrings()) {
                                    objStringToValue2 = stringToValue(str5);
                                }
                                jSONObject2.accumulate(str6, objStringToValue2);
                            }
                        }
                    } else if (objNextContent != LT) {
                        continue;
                    } else {
                        if (i11 == xMLParserConfiguration.getMaxNestingDepth()) {
                            throw xMLTokener.syntaxError("Maximum nesting depth of " + xMLParserConfiguration.getMaxNestingDepth() + " reached");
                        }
                        if (parse(xMLTokener, jSONObject2, str2, xMLParserConfiguration, i11 + 1)) {
                            if (xMLParserConfiguration.getForceList().contains(str2)) {
                                if (jSONObject2.length() == 0) {
                                    jSONObject.put(str2, new JSONArray());
                                } else if (jSONObject2.length() != 1 || jSONObject2.opt(xMLParserConfiguration.getcDataTagName()) == null) {
                                    jSONObject.append(str2, jSONObject2);
                                } else {
                                    jSONObject.append(str2, jSONObject2.opt(xMLParserConfiguration.getcDataTagName()));
                                }
                            } else if (jSONObject2.length() == 0) {
                                jSONObject.accumulate(str2, "");
                            } else if (jSONObject2.length() != 1 || jSONObject2.opt(xMLParserConfiguration.getcDataTagName()) == null) {
                                if (!xMLParserConfiguration.shouldTrimWhiteSpace()) {
                                    removeEmpty(jSONObject2, xMLParserConfiguration);
                                }
                                jSONObject.accumulate(str2, jSONObject2);
                            } else {
                                jSONObject.accumulate(str2, jSONObject2.opt(xMLParserConfiguration.getcDataTagName()));
                            }
                            return false;
                        }
                    }
                }
            }
        }
    }

    private static void removeEmpty(JSONObject jSONObject, XMLParserConfiguration xMLParserConfiguration) {
        if (jSONObject.has(xMLParserConfiguration.getcDataTagName())) {
            Object obj = jSONObject.get(xMLParserConfiguration.getcDataTagName());
            if (obj instanceof String) {
                if (isStringAllWhiteSpace(obj.toString())) {
                    jSONObject.remove(xMLParserConfiguration.getcDataTagName());
                }
            } else if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                for (int length = jSONArray.length() - 1; length >= 0; length--) {
                    Object obj2 = jSONArray.get(length);
                    if ((obj2 instanceof String) && isStringAllWhiteSpace((String) obj2)) {
                        jSONArray.remove(length);
                    }
                }
                if (jSONArray.isEmpty()) {
                    jSONObject.remove(xMLParserConfiguration.getcDataTagName());
                }
            }
        }
    }

    private static Number stringToNumber(String str) throws NumberFormatException {
        char cCharAt = str.charAt(0);
        if ((cCharAt < '0' || cCharAt > '9') && cCharAt != '-') {
            throw new NumberFormatException("val [" + str + "] is not a valid number.");
        }
        if (isDecimalNotation(str)) {
            try {
                try {
                    BigDecimal bigDecimal = new BigDecimal(str);
                    return (cCharAt == '-' && BigDecimal.ZERO.compareTo(bigDecimal) == 0) ? Double.valueOf(-0.0d) : bigDecimal;
                } catch (NumberFormatException unused) {
                    Double dValueOf = Double.valueOf(str);
                    if (!dValueOf.isNaN() && !dValueOf.isInfinite()) {
                        return dValueOf;
                    }
                    throw new NumberFormatException("val [" + str + "] is not a valid number.");
                }
            } catch (NumberFormatException unused2) {
                throw new NumberFormatException("val [" + str + "] is not a valid number.");
            }
            throw new NumberFormatException("val [" + str + "] is not a valid number.");
        }
        if (cCharAt == '0' && str.length() > 1) {
            char cCharAt2 = str.charAt(1);
            if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                throw new NumberFormatException("val [" + str + "] is not a valid number.");
            }
        } else if (cCharAt == '-' && str.length() > 2) {
            char cCharAt3 = str.charAt(1);
            char cCharAt4 = str.charAt(2);
            if (cCharAt3 == '0' && cCharAt4 >= '0' && cCharAt4 <= '9') {
                throw new NumberFormatException("val [" + str + "] is not a valid number.");
            }
        }
        BigInteger bigInteger = new BigInteger(str);
        return bigInteger.bitLength() <= 31 ? Integer.valueOf(bigInteger.intValue()) : bigInteger.bitLength() <= 63 ? Long.valueOf(bigInteger.longValue()) : bigInteger;
    }

    public static Object stringToValue(String str, XMLXsiTypeConverter<?> xMLXsiTypeConverter) {
        return xMLXsiTypeConverter != null ? xMLXsiTypeConverter.convert(str) : stringToValue(str);
    }

    public static JSONObject toJSONObject(String str) throws JSONException {
        return toJSONObject(str, XMLParserConfiguration.ORIGINAL);
    }

    public static String toString(Object obj) throws JSONException {
        return toString(obj, (String) null, XMLParserConfiguration.ORIGINAL);
    }

    public static String unescape(String str) {
        StringBuilder sb2 = new StringBuilder(str.length());
        int length = str.length();
        int length2 = 0;
        while (length2 < length) {
            char cCharAt = str.charAt(length2);
            if (cCharAt == '&') {
                int iIndexOf = str.indexOf(59, length2);
                if (iIndexOf > length2) {
                    String strSubstring = str.substring(length2 + 1, iIndexOf);
                    sb2.append(XMLTokener.unescapeEntity(strSubstring));
                    length2 += strSubstring.length() + 1;
                } else {
                    sb2.append(cCharAt);
                }
            } else {
                sb2.append(cCharAt);
            }
            length2++;
        }
        return sb2.toString();
    }

    public static JSONObject toJSONObject(Reader reader) throws JSONException {
        return toJSONObject(reader, XMLParserConfiguration.ORIGINAL);
    }

    public static String toString(Object obj, String str) {
        return toString(obj, str, XMLParserConfiguration.ORIGINAL);
    }

    public static Object stringToValue(String str) {
        if ("".equals(str)) {
            return str;
        }
        if ("true".equalsIgnoreCase(str)) {
            return Boolean.TRUE;
        }
        if ("false".equalsIgnoreCase(str)) {
            return Boolean.FALSE;
        }
        if (Address.ADDRESS_NULL_PLACEHOLDER.equalsIgnoreCase(str)) {
            return JSONObject.NULL;
        }
        char cCharAt = str.charAt(0);
        if ((cCharAt < '0' || cCharAt > '9') && cCharAt != '-') {
            return str;
        }
        try {
            return stringToNumber(str);
        } catch (Exception unused) {
            return str;
        }
    }

    public static JSONObject toJSONObject(Reader reader, boolean z11) throws JSONException {
        if (z11) {
            return toJSONObject(reader, XMLParserConfiguration.KEEP_STRINGS);
        }
        return toJSONObject(reader, XMLParserConfiguration.ORIGINAL);
    }

    public static String toString(Object obj, String str, XMLParserConfiguration xMLParserConfiguration) throws JSONException {
        return toString(obj, str, xMLParserConfiguration, 0, 0);
    }

    private static String toString(Object obj, String str, XMLParserConfiguration xMLParserConfiguration, int i11, int i12) throws JSONException {
        JSONArray jSONArray;
        JSONObject jSONObject;
        char c11;
        int i13 = i12;
        StringBuilder sb2 = new StringBuilder();
        if (obj instanceof JSONObject) {
            char c12 = '<';
            if (str != null) {
                sb2.append(indent(i13));
                sb2.append('<');
                sb2.append(str);
                sb2.append('>');
                if (i11 > 0) {
                    sb2.append("\n");
                    i13 += i11;
                }
            }
            JSONObject jSONObject2 = (JSONObject) obj;
            for (String str2 : jSONObject2.keySet()) {
                Object objOpt = jSONObject2.opt(str2);
                if (objOpt == null) {
                    objOpt = "";
                } else if (objOpt.getClass().isArray()) {
                    objOpt = new JSONArray(objOpt);
                }
                if (str2.equals(xMLParserConfiguration.getcDataTagName())) {
                    if (objOpt instanceof JSONArray) {
                        JSONArray jSONArray2 = (JSONArray) objOpt;
                        int length = jSONArray2.length();
                        int i14 = 0;
                        while (i14 < length) {
                            if (i14 > 0) {
                                sb2.append('\n');
                            }
                            sb2.append(escape(jSONArray2.opt(i14).toString()));
                            i14++;
                            c12 = '<';
                        }
                        jSONObject = jSONObject2;
                        c11 = c12;
                        jSONObject2 = jSONObject;
                        c12 = c11;
                    } else {
                        sb2.append(escape(objOpt.toString()));
                        jSONObject = jSONObject2;
                    }
                } else if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray3 = (JSONArray) objOpt;
                    int length2 = jSONArray3.length();
                    int i15 = 0;
                    while (i15 < length2) {
                        JSONObject jSONObject3 = jSONObject2;
                        Object objOpt2 = jSONArray3.opt(i15);
                        int i16 = length2;
                        if (objOpt2 instanceof JSONArray) {
                            sb2.append('<');
                            sb2.append(str2);
                            sb2.append('>');
                            sb2.append(toString(objOpt2, null, xMLParserConfiguration, i11, i13));
                            sb2.append("</");
                            sb2.append(str2);
                            sb2.append('>');
                        } else {
                            sb2.append(toString(objOpt2, str2, xMLParserConfiguration, i11, i13));
                        }
                        i15++;
                        jSONObject2 = jSONObject3;
                        length2 = i16;
                    }
                    jSONObject = jSONObject2;
                } else {
                    jSONObject = jSONObject2;
                    if ("".equals(objOpt)) {
                        if (xMLParserConfiguration.isCloseEmptyTag()) {
                            sb2.append(indent(i13));
                            sb2.append('<');
                            sb2.append(str2);
                            sb2.append(">");
                            sb2.append("</");
                            sb2.append(str2);
                            sb2.append(">");
                            if (i11 > 0) {
                                sb2.append("\n");
                            }
                        } else {
                            sb2.append(indent(i13));
                            c11 = '<';
                            sb2.append('<');
                            sb2.append(str2);
                            sb2.append("/>");
                            if (i11 > 0) {
                                sb2.append("\n");
                            }
                        }
                    } else {
                        c11 = '<';
                        sb2.append(toString(objOpt, str2, xMLParserConfiguration, i11, i13));
                    }
                    jSONObject2 = jSONObject;
                    c12 = c11;
                }
                c11 = '<';
                jSONObject2 = jSONObject;
                c12 = c11;
            }
            if (str != null) {
                sb2.append(indent(i13 - i11));
                sb2.append("</");
                sb2.append(str);
                sb2.append('>');
                if (i11 > 0) {
                    sb2.append("\n");
                }
            }
            return sb2.toString();
        }
        if (obj != null && ((obj instanceof JSONArray) || obj.getClass().isArray())) {
            if (obj.getClass().isArray()) {
                jSONArray = new JSONArray(obj);
            } else {
                jSONArray = (JSONArray) obj;
            }
            int length3 = jSONArray.length();
            for (int i17 = 0; i17 < length3; i17++) {
                sb2.append(toString(jSONArray.opt(i17), str == null ? "array" : str, xMLParserConfiguration, i11, i13));
            }
            return sb2.toString();
        }
        String strEscape = obj == null ? Address.ADDRESS_NULL_PLACEHOLDER : escape(obj.toString());
        String str3 = i11 > 0 ? "\n" : "";
        if (str == null) {
            return indent(i13) + "\"" + strEscape + "\"" + str3;
        }
        if (strEscape.length() == 0) {
            return indent(i13) + "<" + str + "/>" + str3;
        }
        return indent(i13) + "<" + str + ">" + strEscape + "</" + str + ">" + str3;
    }

    public static JSONObject toJSONObject(Reader reader, XMLParserConfiguration xMLParserConfiguration) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        XMLTokener xMLTokener = new XMLTokener(reader, xMLParserConfiguration);
        while (xMLTokener.more()) {
            xMLTokener.skipPast("<");
            if (xMLTokener.more()) {
                parse(xMLTokener, jSONObject, null, xMLParserConfiguration, 0);
            }
        }
        return jSONObject;
    }

    public static JSONObject toJSONObject(String str, boolean z11) throws JSONException {
        return toJSONObject(new StringReader(str), z11);
    }

    public static JSONObject toJSONObject(String str, XMLParserConfiguration xMLParserConfiguration) throws JSONException {
        return toJSONObject(new StringReader(str), xMLParserConfiguration);
    }

    public static String toString(Object obj, int i11) {
        return toString(obj, null, XMLParserConfiguration.ORIGINAL, i11);
    }

    public static String toString(Object obj, String str, int i11) {
        return toString(obj, str, XMLParserConfiguration.ORIGINAL, i11);
    }

    public static String toString(Object obj, String str, XMLParserConfiguration xMLParserConfiguration, int i11) throws JSONException {
        return toString(obj, str, xMLParserConfiguration, i11, 0);
    }
}
