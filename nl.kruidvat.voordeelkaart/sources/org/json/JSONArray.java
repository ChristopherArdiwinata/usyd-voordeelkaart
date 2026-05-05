package org.json;

import com.adjust.sdk.Constants;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class JSONArray implements Iterable<Object> {
    private JSONParserConfiguration jsonParserConfiguration;
    private JSONTokener jsonTokener;
    private final ArrayList<Object> myArrayList;

    public JSONArray() {
        this.myArrayList = new ArrayList<>();
    }

    private void addAll(Collection<?> collection, boolean z11, int i11, JSONParserConfiguration jSONParserConfiguration) {
        ArrayList<Object> arrayList = this.myArrayList;
        arrayList.ensureCapacity(arrayList.size() + collection.size());
        if (z11) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                put(JSONObject.wrap(it.next(), i11 + 1, jSONParserConfiguration));
            }
        } else {
            Iterator<?> it2 = collection.iterator();
            while (it2.hasNext()) {
                put(it2.next());
            }
        }
    }

    private static JSONException wrongValueFormatException(int i11, String str, Object obj, Throwable th2) {
        if (obj == null) {
            return new JSONException("JSONArray[" + i11 + "] is not a " + str + " (null).", th2);
        }
        if ((obj instanceof Map) || (obj instanceof Iterable) || (obj instanceof JSONObject)) {
            return new JSONException("JSONArray[" + i11 + "] is not a " + str + " (" + obj.getClass() + ").", th2);
        }
        return new JSONException("JSONArray[" + i11 + "] is not a " + str + " (" + obj.getClass() + " : " + obj + ").", th2);
    }

    public void clear() {
        this.myArrayList.clear();
    }

    public Object get(int i11) throws JSONException {
        Object objOpt = opt(i11);
        if (objOpt != null) {
            return objOpt;
        }
        throw new JSONException("JSONArray[" + i11 + "] not found.");
    }

    public BigDecimal getBigDecimal(int i11) throws JSONException {
        Object obj = get(i11);
        BigDecimal bigDecimalObjectToBigDecimal = JSONObject.objectToBigDecimal(obj, null);
        if (bigDecimalObjectToBigDecimal != null) {
            return bigDecimalObjectToBigDecimal;
        }
        throw wrongValueFormatException(i11, "BigDecimal", obj, null);
    }

    public BigInteger getBigInteger(int i11) throws JSONException {
        Object obj = get(i11);
        BigInteger bigIntegerObjectToBigInteger = JSONObject.objectToBigInteger(obj, null);
        if (bigIntegerObjectToBigInteger != null) {
            return bigIntegerObjectToBigInteger;
        }
        throw wrongValueFormatException(i11, "BigInteger", obj, null);
    }

    public boolean getBoolean(int i11) throws JSONException {
        Object obj = get(i11);
        if (obj.equals(Boolean.FALSE)) {
            return false;
        }
        boolean z11 = obj instanceof String;
        if (z11 && ((String) obj).equalsIgnoreCase("false")) {
            return false;
        }
        if (obj.equals(Boolean.TRUE)) {
            return true;
        }
        if (z11 && ((String) obj).equalsIgnoreCase("true")) {
            return true;
        }
        throw wrongValueFormatException(i11, "boolean", obj, null);
    }

    public double getDouble(int i11) throws JSONException {
        Object obj = get(i11);
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        try {
            return Double.parseDouble(obj.toString());
        } catch (Exception e11) {
            throw wrongValueFormatException(i11, "double", obj, e11);
        }
    }

    public <E extends Enum<E>> E getEnum(Class<E> cls, int i11) throws JSONException {
        E e11 = (E) optEnum(cls, i11);
        if (e11 != null) {
            return e11;
        }
        throw wrongValueFormatException(i11, "enum of type " + JSONObject.quote(cls.getSimpleName()), opt(i11), null);
    }

    public float getFloat(int i11) throws JSONException {
        Object obj = get(i11);
        if (obj instanceof Number) {
            return ((Number) obj).floatValue();
        }
        try {
            return Float.parseFloat(obj.toString());
        } catch (Exception e11) {
            throw wrongValueFormatException(i11, "float", obj, e11);
        }
    }

    public int getInt(int i11) throws JSONException {
        Object obj = get(i11);
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        try {
            return Integer.parseInt(obj.toString());
        } catch (Exception e11) {
            throw wrongValueFormatException(i11, "int", obj, e11);
        }
    }

    public JSONArray getJSONArray(int i11) throws JSONException {
        Object obj = get(i11);
        if (obj instanceof JSONArray) {
            return (JSONArray) obj;
        }
        throw wrongValueFormatException(i11, "JSONArray", obj, null);
    }

    public JSONObject getJSONObject(int i11) throws JSONException {
        Object obj = get(i11);
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        throw wrongValueFormatException(i11, "JSONObject", obj, null);
    }

    public long getLong(int i11) throws JSONException {
        Object obj = get(i11);
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        try {
            return Long.parseLong(obj.toString());
        } catch (Exception e11) {
            throw wrongValueFormatException(i11, Constants.LONG, obj, e11);
        }
    }

    public Number getNumber(int i11) throws JSONException {
        Object obj = get(i11);
        try {
            return obj instanceof Number ? (Number) obj : JSONObject.stringToNumber(obj.toString());
        } catch (Exception e11) {
            throw wrongValueFormatException(i11, "number", obj, e11);
        }
    }

    public String getString(int i11) throws JSONException {
        Object obj = get(i11);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw wrongValueFormatException(i11, "String", obj, null);
    }

    public boolean isEmpty() {
        return this.myArrayList.isEmpty();
    }

    public boolean isNull(int i11) {
        return JSONObject.NULL.equals(opt(i11));
    }

    @Override // java.lang.Iterable
    public Iterator<Object> iterator() {
        return this.myArrayList.iterator();
    }

    public String join(String str) throws JSONException {
        int length = length();
        if (length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(JSONObject.valueToString(this.myArrayList.get(0)));
        for (int i11 = 1; i11 < length; i11++) {
            sb2.append(str);
            sb2.append(JSONObject.valueToString(this.myArrayList.get(i11)));
        }
        return sb2.toString();
    }

    public int length() {
        return this.myArrayList.size();
    }

    public Object opt(int i11) {
        if (i11 < 0 || i11 >= length()) {
            return null;
        }
        return this.myArrayList.get(i11);
    }

    public BigDecimal optBigDecimal(int i11, BigDecimal bigDecimal) {
        return JSONObject.objectToBigDecimal(opt(i11), bigDecimal);
    }

    public BigInteger optBigInteger(int i11, BigInteger bigInteger) {
        return JSONObject.objectToBigInteger(opt(i11), bigInteger);
    }

    public boolean optBoolean(int i11) {
        return optBoolean(i11, false);
    }

    public Boolean optBooleanObject(int i11) {
        return optBooleanObject(i11, Boolean.FALSE);
    }

    public double optDouble(int i11) {
        return optDouble(i11, Double.NaN);
    }

    public Double optDoubleObject(int i11) {
        return optDoubleObject(i11, Double.valueOf(Double.NaN));
    }

    public <E extends Enum<E>> E optEnum(Class<E> cls, int i11) {
        return (E) optEnum(cls, i11, null);
    }

    public float optFloat(int i11) {
        return optFloat(i11, Float.NaN);
    }

    public Float optFloatObject(int i11) {
        return optFloatObject(i11, Float.valueOf(Float.NaN));
    }

    public int optInt(int i11) {
        return optInt(i11, 0);
    }

    public Integer optIntegerObject(int i11) {
        return optIntegerObject(i11, 0);
    }

    public JSONArray optJSONArray(int i11) {
        return optJSONArray(i11, null);
    }

    public JSONObject optJSONObject(int i11) {
        return optJSONObject(i11, null);
    }

    public long optLong(int i11) {
        return optLong(i11, 0L);
    }

    public Long optLongObject(int i11) {
        return optLongObject(i11, 0L);
    }

    public Number optNumber(int i11) {
        return optNumber(i11, null);
    }

    public Object optQuery(String str) {
        return optQuery(new JSONPointer(str));
    }

    public String optString(int i11) {
        return optString(i11, "");
    }

    public JSONArray put(boolean z11) {
        return put(z11 ? Boolean.TRUE : Boolean.FALSE);
    }

    public JSONArray putAll(Collection<?> collection) {
        addAll((Iterable<?>) collection, false);
        return this;
    }

    public Object query(String str) {
        return query(new JSONPointer(str));
    }

    public Object remove(int i11) {
        if (i11 < 0 || i11 >= length()) {
            return null;
        }
        return this.myArrayList.remove(i11);
    }

    public boolean similar(Object obj) {
        if (!(obj instanceof JSONArray)) {
            return false;
        }
        int length = length();
        JSONArray jSONArray = (JSONArray) obj;
        if (length != jSONArray.length()) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            Object obj2 = this.myArrayList.get(i11);
            Object obj3 = jSONArray.myArrayList.get(i11);
            if (obj2 != obj3) {
                if (obj2 == null) {
                    return false;
                }
                if (obj2 instanceof JSONObject) {
                    if (!((JSONObject) obj2).similar(obj3)) {
                        return false;
                    }
                } else if (obj2 instanceof JSONArray) {
                    if (!((JSONArray) obj2).similar(obj3)) {
                        return false;
                    }
                } else if ((obj2 instanceof Number) && (obj3 instanceof Number)) {
                    if (!JSONObject.isNumberSimilar((Number) obj2, (Number) obj3)) {
                        return false;
                    }
                } else if ((obj2 instanceof JSONString) && (obj3 instanceof JSONString)) {
                    if (!((JSONString) obj2).toJSONString().equals(((JSONString) obj3).toJSONString())) {
                        return false;
                    }
                } else if (!obj2.equals(obj3)) {
                    return false;
                }
            }
        }
        return true;
    }

    public JSONObject toJSONObject(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.isEmpty() || isEmpty()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(jSONArray.length());
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            jSONObject.put(jSONArray.getString(i11), opt(i11));
        }
        return jSONObject;
    }

    public List<Object> toList() {
        ArrayList arrayList = new ArrayList(this.myArrayList.size());
        for (Object obj : this.myArrayList) {
            if (obj == null || JSONObject.NULL.equals(obj)) {
                arrayList.add(null);
            } else if (obj instanceof JSONArray) {
                arrayList.add(((JSONArray) obj).toList());
            } else if (obj instanceof JSONObject) {
                arrayList.add(((JSONObject) obj).toMap());
            } else {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public String toString() {
        try {
            return toString(0);
        } catch (Exception unused) {
            return null;
        }
    }

    public Writer write(Writer writer) throws JSONException {
        return write(writer, 0, 0);
    }

    public boolean optBoolean(int i11, boolean z11) {
        try {
            return getBoolean(i11);
        } catch (Exception unused) {
            return z11;
        }
    }

    public Boolean optBooleanObject(int i11, Boolean bool) {
        try {
            return Boolean.valueOf(getBoolean(i11));
        } catch (Exception unused) {
            return bool;
        }
    }

    public double optDouble(int i11, double d11) {
        Number numberOptNumber = optNumber(i11, null);
        return numberOptNumber == null ? d11 : numberOptNumber.doubleValue();
    }

    public Double optDoubleObject(int i11, Double d11) {
        Number numberOptNumber = optNumber(i11, null);
        return numberOptNumber == null ? d11 : Double.valueOf(numberOptNumber.doubleValue());
    }

    public <E extends Enum<E>> E optEnum(Class<E> cls, int i11, E e11) {
        Object objOpt;
        try {
            objOpt = opt(i11);
        } catch (IllegalArgumentException | NullPointerException unused) {
        }
        return JSONObject.NULL.equals(objOpt) ? e11 : cls.isAssignableFrom(objOpt.getClass()) ? (E) objOpt : (E) Enum.valueOf(cls, objOpt.toString());
    }

    public float optFloat(int i11, float f11) {
        Number numberOptNumber = optNumber(i11, null);
        return numberOptNumber == null ? f11 : numberOptNumber.floatValue();
    }

    public Float optFloatObject(int i11, Float f11) {
        Number numberOptNumber = optNumber(i11, null);
        return numberOptNumber == null ? f11 : Float.valueOf(numberOptNumber.floatValue());
    }

    public int optInt(int i11, int i12) {
        Number numberOptNumber = optNumber(i11, null);
        return numberOptNumber == null ? i12 : numberOptNumber.intValue();
    }

    public Integer optIntegerObject(int i11, Integer num) {
        Number numberOptNumber = optNumber(i11, null);
        return numberOptNumber == null ? num : Integer.valueOf(numberOptNumber.intValue());
    }

    public JSONArray optJSONArray(int i11, JSONArray jSONArray) {
        Object objOpt = opt(i11);
        return objOpt instanceof JSONArray ? (JSONArray) objOpt : jSONArray;
    }

    public JSONObject optJSONObject(int i11, JSONObject jSONObject) {
        Object objOpt = opt(i11);
        return objOpt instanceof JSONObject ? (JSONObject) objOpt : jSONObject;
    }

    public long optLong(int i11, long j11) {
        Number numberOptNumber = optNumber(i11, null);
        return numberOptNumber == null ? j11 : numberOptNumber.longValue();
    }

    public Long optLongObject(int i11, Long l11) {
        Number numberOptNumber = optNumber(i11, null);
        return numberOptNumber == null ? l11 : Long.valueOf(numberOptNumber.longValue());
    }

    public Number optNumber(int i11, Number number) {
        Object objOpt = opt(i11);
        if (!JSONObject.NULL.equals(objOpt)) {
            if (objOpt instanceof Number) {
                return (Number) objOpt;
            }
            if (objOpt instanceof String) {
                try {
                    return JSONObject.stringToNumber((String) objOpt);
                } catch (Exception unused) {
                }
            }
        }
        return number;
    }

    public Object optQuery(JSONPointer jSONPointer) {
        try {
            return jSONPointer.queryFrom(this);
        } catch (JSONPointerException unused) {
            return null;
        }
    }

    public String optString(int i11, String str) {
        Object objOpt = opt(i11);
        return JSONObject.NULL.equals(objOpt) ? str : objOpt.toString();
    }

    public JSONArray put(Collection<?> collection) {
        return put(new JSONArray(collection));
    }

    public JSONArray putAll(Iterable<?> iterable) {
        addAll(iterable, false);
        return this;
    }

    public Object query(JSONPointer jSONPointer) {
        return jSONPointer.queryFrom(this);
    }

    public String toString(int i11) throws JSONException {
        return write(new StringBuilderWriter(Math.max(this.myArrayList.size() * 2, 16)), i11, 0).toString();
    }

    public Writer write(Writer writer, int i11, int i12) throws JSONException {
        try {
            int length = length();
            writer.write(91);
            int i13 = 0;
            if (length == 1) {
                try {
                    JSONObject.writeValue(writer, this.myArrayList.get(0), i11, i12);
                } catch (Exception e11) {
                    throw new JSONException("Unable to write JSONArray value at index: 0", e11);
                }
            } else if (length != 0) {
                int i14 = i12 + i11;
                boolean z11 = false;
                while (i13 < length) {
                    if (z11) {
                        writer.write(44);
                    }
                    if (i11 > 0) {
                        writer.write(10);
                    }
                    JSONObject.indent(writer, i14);
                    try {
                        JSONObject.writeValue(writer, this.myArrayList.get(i13), i11, i14);
                        i13++;
                        z11 = true;
                    } catch (Exception e12) {
                        throw new JSONException("Unable to write JSONArray value at index: " + i13, e12);
                    }
                }
                if (i11 > 0) {
                    writer.write(10);
                }
                JSONObject.indent(writer, i12);
            }
            writer.write(93);
            return writer;
        } catch (IOException e13) {
            throw new JSONException(e13);
        }
    }

    public JSONArray(JSONTokener jSONTokener) throws JSONException {
        this(jSONTokener, new JSONParserConfiguration());
    }

    public JSONArray put(double d11) throws JSONException {
        return put(Double.valueOf(d11));
    }

    public JSONArray putAll(JSONArray jSONArray) {
        this.myArrayList.addAll(jSONArray.myArrayList);
        return this;
    }

    public JSONArray(JSONTokener jSONTokener, JSONParserConfiguration jSONParserConfiguration) throws JSONException {
        this();
        if (this.jsonParserConfiguration == null) {
            this.jsonParserConfiguration = jSONParserConfiguration;
        }
        if (this.jsonTokener == null) {
            this.jsonTokener = jSONTokener;
            jSONTokener.setJsonParserConfiguration(this.jsonParserConfiguration);
        }
        if (jSONTokener.nextClean() == '[') {
            char cNextClean = jSONTokener.nextClean();
            if (cNextClean == 0) {
                throw jSONTokener.syntaxError("Expected a ',' or ']'");
            }
            if (cNextClean == ']') {
                return;
            }
            jSONTokener.back();
            while (true) {
                if (jSONTokener.nextClean() == ',') {
                    jSONTokener.back();
                    this.myArrayList.add(JSONObject.NULL);
                } else {
                    jSONTokener.back();
                    this.myArrayList.add(jSONTokener.nextValue());
                }
                char cNextClean2 = jSONTokener.nextClean();
                if (cNextClean2 == 0) {
                    throw jSONTokener.syntaxError("Expected a ',' or ']'");
                }
                if (cNextClean2 != ',') {
                    if (cNextClean2 != ']') {
                        throw jSONTokener.syntaxError("Expected a ',' or ']'");
                    }
                    return;
                }
                char cNextClean3 = jSONTokener.nextClean();
                if (cNextClean3 == 0) {
                    throw jSONTokener.syntaxError("Expected a ',' or ']'");
                }
                if (cNextClean3 == ']') {
                    if (jSONParserConfiguration.isStrictMode()) {
                        throw jSONTokener.syntaxError("Strict mode error: Expected another array element");
                    }
                    return;
                } else {
                    if (cNextClean3 == ',') {
                        if (jSONParserConfiguration.isStrictMode()) {
                            throw jSONTokener.syntaxError("Strict mode error: Expected a valid array element");
                        }
                        return;
                    }
                    jSONTokener.back();
                }
            }
        } else {
            throw jSONTokener.syntaxError("A JSONArray text must start with '['");
        }
    }

    public JSONArray put(float f11) throws JSONException {
        return put(Float.valueOf(f11));
    }

    public JSONArray putAll(Object obj) throws JSONException {
        addAll(obj, false);
        return this;
    }

    public JSONArray put(int i11) {
        return put(Integer.valueOf(i11));
    }

    private void addAll(Iterable<?> iterable, boolean z11) {
        if (z11) {
            Iterator<?> it = iterable.iterator();
            while (it.hasNext()) {
                put(JSONObject.wrap(it.next()));
            }
        } else {
            Iterator<?> it2 = iterable.iterator();
            while (it2.hasNext()) {
                put(it2.next());
            }
        }
    }

    public JSONArray put(long j11) {
        return put(Long.valueOf(j11));
    }

    public JSONArray put(Map<?, ?> map) {
        return put(new JSONObject(map));
    }

    public JSONArray put(Object obj) {
        JSONObject.testValidity(obj);
        this.myArrayList.add(obj);
        return this;
    }

    private void addAll(Object obj, boolean z11) throws JSONException {
        addAll(obj, z11, 0);
    }

    public JSONArray put(int i11, boolean z11) throws JSONException {
        return put(i11, z11 ? Boolean.TRUE : Boolean.FALSE);
    }

    private void addAll(Object obj, boolean z11, int i11) {
        addAll(obj, z11, i11, new JSONParserConfiguration());
    }

    public JSONArray put(int i11, Collection<?> collection) throws JSONException {
        return put(i11, new JSONArray(collection));
    }

    private void addAll(Object obj, boolean z11, int i11, JSONParserConfiguration jSONParserConfiguration) throws JSONException {
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            ArrayList<Object> arrayList = this.myArrayList;
            arrayList.ensureCapacity(arrayList.size() + length);
            int i12 = 0;
            if (z11) {
                while (i12 < length) {
                    put(JSONObject.wrap(Array.get(obj, i12), i11 + 1, jSONParserConfiguration));
                    i12++;
                }
                return;
            } else {
                while (i12 < length) {
                    put(Array.get(obj, i12));
                    i12++;
                }
                return;
            }
        }
        if (obj instanceof JSONArray) {
            this.myArrayList.addAll(((JSONArray) obj).myArrayList);
        } else if (obj instanceof Collection) {
            addAll((Collection<?>) obj, z11, i11, jSONParserConfiguration);
        } else {
            if (obj instanceof Iterable) {
                addAll((Iterable<?>) obj, z11);
                return;
            }
            throw new JSONException("JSONArray initial value should be a string or collection or array.");
        }
    }

    public JSONArray put(int i11, double d11) throws JSONException {
        return put(i11, Double.valueOf(d11));
    }

    public JSONArray put(int i11, float f11) throws JSONException {
        return put(i11, Float.valueOf(f11));
    }

    public JSONArray put(int i11, int i12) throws JSONException {
        return put(i11, Integer.valueOf(i12));
    }

    public JSONArray put(int i11, long j11) throws JSONException {
        return put(i11, Long.valueOf(j11));
    }

    public JSONArray put(int i11, Map<?, ?> map) throws JSONException {
        put(i11, new JSONObject(map, new JSONParserConfiguration()));
        return this;
    }

    public JSONArray put(int i11, Map<?, ?> map, JSONParserConfiguration jSONParserConfiguration) throws JSONException {
        put(i11, new JSONObject(map, jSONParserConfiguration));
        return this;
    }

    public JSONArray put(int i11, Object obj) throws JSONException {
        if (i11 >= 0) {
            if (i11 < length()) {
                JSONObject.testValidity(obj);
                this.myArrayList.set(i11, obj);
                return this;
            }
            if (i11 == length()) {
                return put(obj);
            }
            this.myArrayList.ensureCapacity(i11 + 1);
            while (i11 != length()) {
                this.myArrayList.add(JSONObject.NULL);
            }
            return put(obj);
        }
        throw new JSONException("JSONArray[" + i11 + "] not found.");
    }

    public JSONArray(String str) throws JSONException {
        this(str, new JSONParserConfiguration());
        if (this.jsonParserConfiguration.isStrictMode() && this.jsonTokener.nextClean() != 0) {
            throw this.jsonTokener.syntaxError("Strict mode error: Unparsed characters found at end of input text");
        }
    }

    public JSONArray(String str, JSONParserConfiguration jSONParserConfiguration) throws JSONException {
        this(new JSONTokener(str), jSONParserConfiguration);
        if (this.jsonParserConfiguration.isStrictMode() && this.jsonTokener.nextClean() != 0) {
            throw this.jsonTokener.syntaxError("Strict mode error: Unparsed characters found at end of input text");
        }
    }

    public JSONArray(Collection<?> collection) {
        this(collection, 0, new JSONParserConfiguration());
    }

    public JSONArray(Collection<?> collection, JSONParserConfiguration jSONParserConfiguration) {
        this(collection, 0, jSONParserConfiguration);
    }

    JSONArray(Collection<?> collection, int i11, JSONParserConfiguration jSONParserConfiguration) {
        if (i11 > jSONParserConfiguration.getMaxNestingDepth()) {
            throw new JSONException("JSONArray has reached recursion depth limit of " + jSONParserConfiguration.getMaxNestingDepth());
        }
        if (collection == null) {
            this.myArrayList = new ArrayList<>();
        } else {
            this.myArrayList = new ArrayList<>(collection.size());
            addAll(collection, true, i11, jSONParserConfiguration);
        }
    }

    public JSONArray(Iterable<?> iterable) {
        this();
        if (iterable == null) {
            return;
        }
        addAll(iterable, true);
    }

    public JSONArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            this.myArrayList = new ArrayList<>();
        } else {
            this.myArrayList = new ArrayList<>(jSONArray.myArrayList);
        }
    }

    public JSONArray(Object obj) throws JSONException {
        this();
        if (obj.getClass().isArray()) {
            addAll(obj, true, 0);
            return;
        }
        throw new JSONException("JSONArray initial value should be a string or collection or array.");
    }

    public JSONArray(int i11) throws JSONException {
        if (i11 >= 0) {
            this.myArrayList = new ArrayList<>(i11);
            return;
        }
        throw new JSONException("JSONArray initial capacity cannot be negative.");
    }
}
