package y70;

import com.adyen.checkout.components.core.Address;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import x70.JsonConfiguration;

/* JADX INFO: compiled from: JsonTreeReader.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ \u0010\r\u001a\u00020\b*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000bH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\nJ\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Ly70/g0;", "", "Lx70/f;", "configuration", "Ly70/a;", "lexer", "<init>", "(Lx70/f;Ly70/a;)V", "Lx70/h;", "i", "()Lx70/h;", "Ll30/c;", "Ll30/j0;", "h", "(Ll30/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "", "isString", "Lx70/e0;", "j", "(Z)Lx70/e0;", "g", "e", "a", "Ly70/a;", "b", "Z", "isLenient", "c", "trailingCommaAllowed", "", "d", "I", "stackDepth", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final JsonReader lexer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean isLenient;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean trailingCommaAllowed;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int stackDepth;

    /* JADX INFO: compiled from: JsonTreeReader.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", f = "JsonTreeReader.kt", l = {R.styleable.AppCompatTheme_toolbarStyle}, m = "invokeSuspend", v = 2)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0002*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ll30/c;", "Ll30/j0;", "Lx70/h;", "it", "<anonymous>", "(Lkotlin/DeepRecursiveScope;V)Lkotlinx/serialization/json/JsonElement;"}, k = 3, mv = {2, 3, 0})
    static final class a extends kotlin.coroutines.jvm.internal.k implements z30.q<l30.c<l30.j0, x70.h>, l30.j0, Continuation<? super x70.h>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f90146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f90147c;

        a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(l30.c<l30.j0, x70.h> cVar, l30.j0 j0Var, Continuation<? super x70.h> continuation) {
            a aVar = g0.this.new a(continuation);
            aVar.f90147c = cVar;
            return aVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            l30.c cVar = (l30.c) this.f90147c;
            Object objF = q30.b.f();
            int i11 = this.f90146b;
            if (i11 == 0) {
                l30.v.b(obj);
                byte bF = g0.this.lexer.F();
                if (bF == 1) {
                    return g0.this.j(true);
                }
                if (bF == 0) {
                    return g0.this.j(false);
                }
                if (bF != 6) {
                    if (bF == 8) {
                        return g0.this.f();
                    }
                    JsonReader.z(g0.this.lexer, "Can't begin reading element, unexpected token", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                g0 g0Var = g0.this;
                this.f90147c = kotlin.coroutines.jvm.internal.l.a(cVar);
                this.f90146b = 1;
                obj = g0Var.h(cVar, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return (x70.h) obj;
        }
    }

    /* JADX INFO: compiled from: JsonTreeReader.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.serialization.json.internal.JsonTreeReader", f = "JsonTreeReader.kt", l = {22}, m = "readObject", v = 2)
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f90149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f90150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f90151c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f90152d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f90153e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f90154f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        byte f90155g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        /* synthetic */ Object f90156h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f90158j;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f90156h = obj;
            this.f90158j |= Integer.MIN_VALUE;
            return g0.this.h(null, this);
        }
    }

    public g0(JsonConfiguration configuration, JsonReader lexer) {
        kotlin.jvm.internal.s.i(configuration, "configuration");
        kotlin.jvm.internal.s.i(lexer, "lexer");
        this.lexer = lexer;
        this.isLenient = configuration.getIsLenient();
        this.trailingCommaAllowed = configuration.getAllowTrailingComma();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final x70.h f() {
        byte bK = this.lexer.k();
        if (this.lexer.F() == 4) {
            JsonReader.z(this.lexer, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        ArrayList arrayList = new ArrayList();
        while (this.lexer.f()) {
            arrayList.add(e());
            bK = this.lexer.k();
            if (bK != 4) {
                JsonReader jsonReader = this.lexer;
                boolean z11 = bK == 9;
                int i11 = jsonReader.currentPosition;
                if (!z11) {
                    JsonReader.z(jsonReader, "Expected end of the array or comma", i11, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        if (bK == 8) {
            this.lexer.l((byte) 9);
        } else if (bK == 4) {
            if (!this.trailingCommaAllowed) {
                w.f(this.lexer, "array");
                throw new KotlinNothingValueException();
            }
            this.lexer.l((byte) 9);
        }
        return new x70.c(arrayList);
    }

    private final x70.h g() {
        return (x70.h) l30.b.b(new l30.a(new a(null)), l30.j0.f45804a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00a6 -> B:27:0x00ad). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(l30.c<l30.j0, x70.h> r22, kotlin.coroutines.Continuation<? super x70.h> r23) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y70.g0.h(l30.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final x70.h i() {
        byte bL = this.lexer.l((byte) 6);
        if (this.lexer.F() == 4) {
            JsonReader.z(this.lexer, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (true) {
            if (!this.lexer.f()) {
                break;
            }
            String strS = this.isLenient ? this.lexer.s() : this.lexer.q();
            this.lexer.l((byte) 5);
            linkedHashMap.put(strS, e());
            bL = this.lexer.k();
            if (bL != 4) {
                if (bL != 7) {
                    JsonReader.z(this.lexer, "Expected end of the object or comma", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        if (bL == 6) {
            this.lexer.l((byte) 7);
        } else if (bL == 4) {
            if (!this.trailingCommaAllowed) {
                w.g(this.lexer, null, 1, null);
                throw new KotlinNothingValueException();
            }
            this.lexer.l((byte) 7);
        }
        return new x70.b0(linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final x70.e0 j(boolean isString) {
        String strS = (this.isLenient || !isString) ? this.lexer.s() : this.lexer.q();
        return (isString || !kotlin.jvm.internal.s.e(strS, Address.ADDRESS_NULL_PLACEHOLDER)) ? new x70.u(strS, isString, null, 4, null) : x70.y.INSTANCE;
    }

    public final x70.h e() {
        byte bF = this.lexer.F();
        if (bF == 1) {
            return j(true);
        }
        if (bF == 0) {
            return j(false);
        }
        if (bF == 6) {
            int i11 = this.stackDepth + 1;
            this.stackDepth = i11;
            this.stackDepth--;
            return i11 == 200 ? g() : i();
        }
        if (bF == 8) {
            return f();
        }
        JsonReader.z(this.lexer, "Cannot read Json element because of unexpected " + y70.b.c(bF), 0, null, 6, null);
        throw new KotlinNothingValueException();
    }
}
