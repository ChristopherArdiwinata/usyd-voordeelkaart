package y70;

import com.adyen.threeds2.R;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;

/* JADX INFO: compiled from: StreamingJsonDecoder.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001f"}, d2 = {"Ly70/u;", "Lv70/a;", "Ly70/a;", "lexer", "Lx70/b;", "json", "<init>", "(Ly70/a;Lx70/b;)V", "Lu70/f;", "descriptor", "", "C", "(Lu70/f;)I", "f", "()I", "", "i", "()J", "", "G", "()B", "", "r", "()S", "b", "Ly70/a;", "Lz70/c;", "c", "Lz70/c;", "()Lz70/c;", "serializersModule", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u extends v70.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final JsonReader lexer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final z70.c serializersModule;

    public u(JsonReader lexer, x70.b json) {
        kotlin.jvm.internal.s.i(lexer, "lexer");
        kotlin.jvm.internal.s.i(json, "json");
        this.lexer = lexer;
        this.serializersModule = json.getSerializersModule();
    }

    @Override // v70.c
    public int C(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        throw new IllegalStateException("unsupported");
    }

    @Override // v70.a, v70.e
    public byte G() {
        JsonReader jsonReader = this.lexer;
        String strS = jsonReader.s();
        try {
            return x60.m0.b(strS);
        } catch (IllegalArgumentException unused) {
            JsonReader.z(jsonReader, "Failed to parse type 'UByte' for input '" + strS + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // v70.c
    /* JADX INFO: renamed from: b, reason: from getter */
    public z70.c getSerializersModule() {
        return this.serializersModule;
    }

    @Override // v70.a, v70.e
    public int f() {
        JsonReader jsonReader = this.lexer;
        String strS = jsonReader.s();
        try {
            return x60.m0.e(strS);
        } catch (IllegalArgumentException unused) {
            JsonReader.z(jsonReader, "Failed to parse type 'UInt' for input '" + strS + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // v70.a, v70.e
    public long i() {
        JsonReader jsonReader = this.lexer;
        String strS = jsonReader.s();
        try {
            return x60.m0.h(strS);
        } catch (IllegalArgumentException unused) {
            JsonReader.z(jsonReader, "Failed to parse type 'ULong' for input '" + strS + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // v70.a, v70.e
    public short r() {
        JsonReader jsonReader = this.lexer;
        String strS = jsonReader.s();
        try {
            return x60.m0.k(strS);
        } catch (IllegalArgumentException unused) {
            JsonReader.z(jsonReader, "Failed to parse type 'UShort' for input '" + strS + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }
}
