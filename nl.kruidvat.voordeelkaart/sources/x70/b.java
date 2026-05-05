package x70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import y70.i0;
import y70.l0;
import y70.m0;
import y70.q0;

/* JADX INFO: compiled from: Json.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00182\u00020\u0001:\u0001\u0012B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u00020\f\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\b\b\u0001\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010 \u001a\u00020\u001a8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d\u0082\u0001\u0001!¨\u0006\""}, d2 = {"Lx70/b;", "", "Lx70/f;", "configuration", "Lz70/c;", "serializersModule", "<init>", "(Lx70/f;Lz70/c;)V", "T", "Ls70/i;", "serializer", "value", "", "b", "(Ls70/i;Ljava/lang/Object;)Ljava/lang/String;", "Ls70/a;", "deserializer", "string", "a", "(Ls70/a;Ljava/lang/String;)Ljava/lang/Object;", "Lx70/f;", "c", "()Lx70/f;", "Lz70/c;", "d", "()Lz70/c;", "Ly70/s;", "Ly70/s;", "e", "()Ly70/s;", "get_schemaCache$kotlinx_serialization_json$annotations", "()V", "_schemaCache", "Lx70/b$a;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final JsonConfiguration configuration;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z70.c serializersModule;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final y70.s _schemaCache;

    /* JADX INFO: renamed from: x70.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Json.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lx70/b$a;", "Lx70/b;", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion extends b {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(new JsonConfiguration(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null), z70.d.a(), null);
        }
    }

    public /* synthetic */ b(JsonConfiguration jsonConfiguration, z70.c cVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(jsonConfiguration, cVar);
    }

    public final <T> T a(s70.a<? extends T> deserializer, String string) {
        kotlin.jvm.internal.s.i(deserializer, "deserializer");
        kotlin.jvm.internal.s.i(string, "string");
        l0 l0VarA = m0.a(this, string);
        T t11 = (T) new i0(this, q0.OBJ, l0VarA, deserializer.getDescriptor(), null).u(deserializer);
        l0VarA.x();
        return t11;
    }

    public final <T> String b(s70.i<? super T> serializer, T value) {
        kotlin.jvm.internal.s.i(serializer, "serializer");
        y70.c0 c0Var = new y70.c0();
        try {
            y70.b0.a(this, c0Var, serializer, value);
            return c0Var.toString();
        } finally {
            c0Var.g();
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final JsonConfiguration getConfiguration() {
        return this.configuration;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public z70.c getSerializersModule() {
        return this.serializersModule;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final y70.s get_schemaCache() {
        return this._schemaCache;
    }

    private b(JsonConfiguration jsonConfiguration, z70.c cVar) {
        this.configuration = jsonConfiguration;
        this.serializersModule = cVar;
        this._schemaCache = new y70.s();
    }
}
