package androidx.work;

import com.adyen.threeds2.R;
import g40.d;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import ra.f;
import ra.w;
import z30.l;

/* JADX INFO: compiled from: Data_.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001a\u001fB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u001b\b\u0010\u0012\u0010\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0004\b\u0003\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0010\u001a\u00020\u000f\"\u0004\b\u0000\u0010\f2\u0006\u0010\t\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001f\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Landroidx/work/b;", "", "other", "<init>", "(Landroidx/work/b;)V", "", "", "values", "(Ljava/util/Map;)V", "key", "d", "(Ljava/lang/String;)Ljava/lang/String;", "T", "Ljava/lang/Class;", "klass", "", "e", "(Ljava/lang/String;Ljava/lang/Class;)Z", "", "f", "()I", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "a", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "keyValueMap", "b", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f8697c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Map<String, Object> values;

    /* JADX INFO: compiled from: Data_.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\u00002\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0016\u0010\bJ\r\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/work/b$a;", "", "<init>", "()V", "", "key", "value", "f", "(Ljava/lang/String;Ljava/lang/Object;)Landroidx/work/b$a;", "", "e", "(Ljava/lang/String;Z)Landroidx/work/b$a;", "g", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/work/b$a;", "Landroidx/work/b;", "data", "c", "(Landroidx/work/b;)Landroidx/work/b$a;", "", "values", "d", "(Ljava/util/Map;)Landroidx/work/b$a;", "b", "a", "()Landroidx/work/b;", "", "Ljava/util/Map;", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Map<String, Object> values = new LinkedHashMap();

        private final a f(String key, Object value) {
            this.values.put(key, value);
            return this;
        }

        public final b a() {
            b bVar = new b((Map<String, ?>) this.values);
            b.INSTANCE.e(bVar);
            return bVar;
        }

        public final a b(String key, Object value) {
            s.i(key, "key");
            Map<String, Object> map = this.values;
            if (value == null) {
                value = null;
            } else {
                d dVarC = o0.c(value.getClass());
                if (!s.e(dVarC, o0.c(Boolean.TYPE)) && !s.e(dVarC, o0.c(Byte.TYPE)) && !s.e(dVarC, o0.c(Integer.TYPE)) && !s.e(dVarC, o0.c(Long.TYPE)) && !s.e(dVarC, o0.c(Float.TYPE)) && !s.e(dVarC, o0.c(Double.TYPE)) && !s.e(dVarC, o0.c(String.class)) && !s.e(dVarC, o0.c(Boolean[].class)) && !s.e(dVarC, o0.c(Byte[].class)) && !s.e(dVarC, o0.c(Integer[].class)) && !s.e(dVarC, o0.c(Long[].class)) && !s.e(dVarC, o0.c(Float[].class)) && !s.e(dVarC, o0.c(Double[].class)) && !s.e(dVarC, o0.c(String[].class))) {
                    if (s.e(dVarC, o0.c(boolean[].class))) {
                        value = f.h((boolean[]) value);
                    } else if (s.e(dVarC, o0.c(byte[].class))) {
                        value = f.i((byte[]) value);
                    } else if (s.e(dVarC, o0.c(int[].class))) {
                        value = f.l((int[]) value);
                    } else if (s.e(dVarC, o0.c(long[].class))) {
                        value = f.m((long[]) value);
                    } else if (s.e(dVarC, o0.c(float[].class))) {
                        value = f.k((float[]) value);
                    } else {
                        if (!s.e(dVarC, o0.c(double[].class))) {
                            throw new IllegalArgumentException("Key " + key + " has invalid type " + dVarC);
                        }
                        value = f.j((double[]) value);
                    }
                }
            }
            map.put(key, value);
            return this;
        }

        public final a c(b data) {
            s.i(data, "data");
            d(data.values);
            return this;
        }

        public final a d(Map<String, ? extends Object> values) {
            s.i(values, "values");
            for (Map.Entry<String, ? extends Object> entry : values.entrySet()) {
                b(entry.getKey(), entry.getValue());
            }
            return this;
        }

        public final a e(String key, boolean value) {
            s.i(key, "key");
            return f(key, Boolean.valueOf(value));
        }

        public final a g(String key, String value) {
            s.i(key, "key");
            return f(key, value);
        }
    }

    /* JADX INFO: renamed from: androidx.work.b$b, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Data_.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013R\u0014\u0010\u0019\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013R\u0014\u0010\u001b\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013R\u0014\u0010\u001c\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0013R\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0013R\u0014\u0010\u001e\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0013R\u0014\u0010\u001f\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0013R\u0014\u0010 \u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u0013R\u0014\u0010!\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u0013R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010'¨\u0006)"}, d2 = {"Landroidx/work/b$b;", "", "<init>", "()V", "Landroidx/work/b;", "data", "", "e", "(Landroidx/work/b;)[B", "bytes", "a", "([B)Landroidx/work/b;", "EMPTY", "Landroidx/work/b;", "", "MAX_DATA_BYTES", "I", "", "TYPE_NULL", "B", "TYPE_BOOLEAN", "TYPE_BYTE", "TYPE_INTEGER", "TYPE_LONG", "TYPE_FLOAT", "TYPE_DOUBLE", "TYPE_STRING", "TYPE_BOOLEAN_ARRAY", "TYPE_BYTE_ARRAY", "TYPE_INTEGER_ARRAY", "TYPE_LONG_ARRAY", "TYPE_FLOAT_ARRAY", "TYPE_DOUBLE_ARRAY", "TYPE_STRING_ARRAY", "", "NULL_STRING_V1", "Ljava/lang/String;", "", "STREAM_MAGIC", m20.a.f49005b, "STREAM_VERSION", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static final boolean b(ByteArrayInputStream byteArrayInputStream) throws IOException {
            byte[] bArr = new byte[2];
            byteArrayInputStream.read(bArr);
            byte b11 = (byte) (-21267);
            boolean z11 = false;
            if (bArr[0] == ((byte) 16777132) && bArr[1] == b11) {
                z11 = true;
            }
            byteArrayInputStream.reset();
            return z11;
        }

        private static final void c(DataInputStream dataInputStream) throws IOException {
            short s11 = dataInputStream.readShort();
            if (s11 != -21521) {
                throw new IllegalStateException(("Magic number doesn't match: " + ((int) s11)).toString());
            }
            short s12 = dataInputStream.readShort();
            if (s12 == 1) {
                return;
            }
            throw new IllegalStateException(("Unsupported version number: " + ((int) s12)).toString());
        }

        private static final Object d(DataInputStream dataInputStream, byte b11) throws IOException {
            if (b11 == 0) {
                return null;
            }
            if (b11 == 1) {
                return Boolean.valueOf(dataInputStream.readBoolean());
            }
            if (b11 == 2) {
                return Byte.valueOf(dataInputStream.readByte());
            }
            if (b11 == 3) {
                return Integer.valueOf(dataInputStream.readInt());
            }
            if (b11 == 4) {
                return Long.valueOf(dataInputStream.readLong());
            }
            if (b11 == 5) {
                return Float.valueOf(dataInputStream.readFloat());
            }
            if (b11 == 6) {
                return Double.valueOf(dataInputStream.readDouble());
            }
            if (b11 == 7) {
                return dataInputStream.readUTF();
            }
            int i11 = 0;
            if (b11 == 8) {
                int i12 = dataInputStream.readInt();
                Boolean[] boolArr = new Boolean[i12];
                while (i11 < i12) {
                    boolArr[i11] = Boolean.valueOf(dataInputStream.readBoolean());
                    i11++;
                }
                return boolArr;
            }
            if (b11 == 9) {
                int i13 = dataInputStream.readInt();
                Byte[] bArr = new Byte[i13];
                while (i11 < i13) {
                    bArr[i11] = Byte.valueOf(dataInputStream.readByte());
                    i11++;
                }
                return bArr;
            }
            if (b11 == 10) {
                int i14 = dataInputStream.readInt();
                Integer[] numArr = new Integer[i14];
                while (i11 < i14) {
                    numArr[i11] = Integer.valueOf(dataInputStream.readInt());
                    i11++;
                }
                return numArr;
            }
            if (b11 == 11) {
                int i15 = dataInputStream.readInt();
                Long[] lArr = new Long[i15];
                while (i11 < i15) {
                    lArr[i11] = Long.valueOf(dataInputStream.readLong());
                    i11++;
                }
                return lArr;
            }
            if (b11 == 12) {
                int i16 = dataInputStream.readInt();
                Float[] fArr = new Float[i16];
                while (i11 < i16) {
                    fArr[i11] = Float.valueOf(dataInputStream.readFloat());
                    i11++;
                }
                return fArr;
            }
            if (b11 == 13) {
                int i17 = dataInputStream.readInt();
                Double[] dArr = new Double[i17];
                while (i11 < i17) {
                    dArr[i11] = Double.valueOf(dataInputStream.readDouble());
                    i11++;
                }
                return dArr;
            }
            if (b11 != 14) {
                throw new IllegalStateException("Unsupported type " + ((int) b11));
            }
            int i18 = dataInputStream.readInt();
            String[] strArr = new String[i18];
            while (i11 < i18) {
                String utf = dataInputStream.readUTF();
                if (s.e(utf, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                    utf = null;
                }
                strArr[i11] = utf;
                i11++;
            }
            return strArr;
        }

        private static final void f(DataOutputStream dataOutputStream, Object[] objArr) throws IOException {
            int i11;
            d dVarC = o0.c(objArr.getClass());
            if (s.e(dVarC, o0.c(Boolean[].class))) {
                i11 = 8;
            } else if (s.e(dVarC, o0.c(Byte[].class))) {
                i11 = 9;
            } else if (s.e(dVarC, o0.c(Integer[].class))) {
                i11 = 10;
            } else if (s.e(dVarC, o0.c(Long[].class))) {
                i11 = 11;
            } else if (s.e(dVarC, o0.c(Float[].class))) {
                i11 = 12;
            } else if (s.e(dVarC, o0.c(Double[].class))) {
                i11 = 13;
            } else {
                if (!s.e(dVarC, o0.c(String[].class))) {
                    throw new IllegalArgumentException("Unsupported value type " + o0.c(objArr.getClass()).t());
                }
                i11 = 14;
            }
            dataOutputStream.writeByte(i11);
            dataOutputStream.writeInt(objArr.length);
            for (Object obj : objArr) {
                if (i11 == 8) {
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                } else if (i11 == 9) {
                    Byte b11 = obj instanceof Byte ? (Byte) obj : null;
                    dataOutputStream.writeByte(b11 != null ? b11.byteValue() : (byte) 0);
                } else if (i11 == 10) {
                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                    dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                } else if (i11 == 11) {
                    Long l11 = obj instanceof Long ? (Long) obj : null;
                    dataOutputStream.writeLong(l11 != null ? l11.longValue() : 0L);
                } else if (i11 == 12) {
                    Float f11 = obj instanceof Float ? (Float) obj : null;
                    dataOutputStream.writeFloat(f11 != null ? f11.floatValue() : 0.0f);
                } else if (i11 == 13) {
                    Double d11 = obj instanceof Double ? (Double) obj : null;
                    dataOutputStream.writeDouble(d11 != null ? d11.doubleValue() : 0.0d);
                } else if (i11 == 14) {
                    String str = obj instanceof String ? (String) obj : null;
                    if (str == null) {
                        str = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                    }
                    dataOutputStream.writeUTF(str);
                }
            }
        }

        private static final void g(DataOutputStream dataOutputStream, String str, Object obj) throws IOException {
            if (obj == null) {
                dataOutputStream.writeByte(0);
            } else if (obj instanceof Boolean) {
                dataOutputStream.writeByte(1);
                dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                dataOutputStream.writeByte(2);
                dataOutputStream.writeByte(((Number) obj).byteValue());
            } else if (obj instanceof Integer) {
                dataOutputStream.writeByte(3);
                dataOutputStream.writeInt(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                dataOutputStream.writeByte(4);
                dataOutputStream.writeLong(((Number) obj).longValue());
            } else if (obj instanceof Float) {
                dataOutputStream.writeByte(5);
                dataOutputStream.writeFloat(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                dataOutputStream.writeByte(6);
                dataOutputStream.writeDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                dataOutputStream.writeByte(7);
                dataOutputStream.writeUTF((String) obj);
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalArgumentException("Unsupported value type " + o0.c(obj.getClass()).u());
                }
                f(dataOutputStream, (Object[]) obj);
            }
            dataOutputStream.writeUTF(str);
        }

        private static final void h(DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeShort(-21521);
            dataOutputStream.writeShort(1);
        }

        public final b a(byte[] bytes) {
            s.i(bytes, "bytes");
            if (bytes.length > 10240) {
                throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
            }
            if (bytes.length == 0) {
                return b.f8697c;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                int i11 = 0;
                if (b(byteArrayInputStream)) {
                    ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        int i12 = objectInputStream.readInt();
                        while (i11 < i12) {
                            linkedHashMap.put(objectInputStream.readUTF(), objectInputStream.readObject());
                            i11++;
                        }
                        v30.b.a(objectInputStream, null);
                    } finally {
                    }
                } else {
                    DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                    try {
                        c(dataInputStream);
                        int i13 = dataInputStream.readInt();
                        while (i11 < i13) {
                            linkedHashMap.put(dataInputStream.readUTF(), d(dataInputStream, dataInputStream.readByte()));
                            i11++;
                        }
                        v30.b.a(dataInputStream, null);
                    } finally {
                    }
                }
            } catch (IOException e11) {
                w.e().d(f.f64892a, "Error in Data#fromByteArray: ", e11);
            } catch (ClassNotFoundException e12) {
                w.e().d(f.f64892a, "Error in Data#fromByteArray: ", e12);
            }
            return new b(linkedHashMap);
        }

        public final byte[] e(b data) {
            s.i(data, "data");
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    h(dataOutputStream);
                    dataOutputStream.writeInt(data.f());
                    for (Map.Entry entry : data.values.entrySet()) {
                        g(dataOutputStream, (String) entry.getKey(), entry.getValue());
                    }
                    dataOutputStream.flush();
                    if (dataOutputStream.size() > 10240) {
                        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    v30.b.a(dataOutputStream, null);
                    s.f(byteArray);
                    return byteArray;
                } finally {
                }
            } catch (IOException e11) {
                w.e().d(f.f64892a, "Error in Data#toByteArray: ", e11);
                return new byte[0];
            }
        }

        private Companion() {
        }
    }

    public b(b other) {
        s.i(other, "other");
        this.values = new HashMap(other.values);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence g(Map.Entry entry) {
        s.i(entry, "<destruct>");
        String str = (String) entry.getKey();
        Object value = entry.getValue();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" : ");
        if (value instanceof Object[]) {
            value = Arrays.toString((Object[]) value);
            s.h(value, "toString(...)");
        }
        sb2.append(value);
        return sb2.toString();
    }

    public final Map<String, Object> c() {
        Map<String, Object> mapUnmodifiableMap = Collections.unmodifiableMap(this.values);
        s.h(mapUnmodifiableMap, "unmodifiableMap(...)");
        return mapUnmodifiableMap;
    }

    public final String d(String key) {
        s.i(key, "key");
        Object obj = this.values.get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final <T> boolean e(String key, Class<T> klass) {
        s.i(key, "key");
        s.i(klass, "klass");
        Object obj = this.values.get(key);
        return obj != null && klass.isAssignableFrom(obj.getClass());
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            r1 = 0
            if (r8 == 0) goto L6a
            java.lang.Class<androidx.work.b> r2 = androidx.work.b.class
            java.lang.Class r3 = r8.getClass()
            boolean r2 = kotlin.jvm.internal.s.e(r2, r3)
            if (r2 != 0) goto L14
            goto L6a
        L14:
            androidx.work.b r8 = (androidx.work.b) r8
            java.util.Map<java.lang.String, java.lang.Object> r2 = r7.values
            java.util.Set r2 = r2.keySet()
            java.util.Map<java.lang.String, java.lang.Object> r3 = r8.values
            java.util.Set r3 = r3.keySet()
            boolean r3 = kotlin.jvm.internal.s.e(r2, r3)
            if (r3 != 0) goto L29
            return r1
        L29:
            java.util.Iterator r2 = r2.iterator()
        L2d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L69
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.util.Map<java.lang.String, java.lang.Object> r4 = r7.values
            java.lang.Object r4 = r4.get(r3)
            java.util.Map<java.lang.String, java.lang.Object> r5 = r8.values
            java.lang.Object r3 = r5.get(r3)
            if (r4 == 0) goto L61
            if (r3 != 0) goto L4a
            goto L61
        L4a:
            boolean r5 = r4 instanceof java.lang.Object[]
            if (r5 == 0) goto L5c
            r5 = r4
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            boolean r6 = r3 instanceof java.lang.Object[]
            if (r6 == 0) goto L5c
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            boolean r3 = kotlin.collections.n.d(r5, r3)
            goto L66
        L5c:
            boolean r3 = kotlin.jvm.internal.s.e(r4, r3)
            goto L66
        L61:
            if (r4 != r3) goto L65
            r3 = r0
            goto L66
        L65:
            r3 = r1
        L66:
            if (r3 != 0) goto L2d
            return r1
        L69:
            return r0
        L6a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.b.equals(java.lang.Object):boolean");
    }

    public final int f() {
        return this.values.size();
    }

    public int hashCode() {
        int iHashCode = 0;
        for (Map.Entry<String, Object> entry : this.values.entrySet()) {
            Object value = entry.getValue();
            iHashCode += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ n.b((Object[]) value) : entry.hashCode();
        }
        return iHashCode * 31;
    }

    public String toString() {
        return "Data {" + u.C0(this.values.entrySet(), null, null, null, 0, null, new l() { // from class: ra.e
            @Override // z30.l
            public final Object invoke(Object obj) {
                return androidx.work.b.g((Map.Entry) obj);
            }
        }, 31, null) + "}";
    }

    public b(Map<String, ?> values) {
        s.i(values, "values");
        this.values = new HashMap(values);
    }
}
