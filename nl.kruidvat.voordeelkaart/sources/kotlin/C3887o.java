package kotlin;

import com.adyen.threeds2.R;
import f2.a1;
import f2.o;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.k;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u0;
import l30.j0;
import l30.v;
import q30.b;
import w60.h;
import w60.j;
import x60.r;
import z30.p;

/* JADX INFO: renamed from: z3.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PausableComposition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002BA\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00108VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lz3/o;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Lf2/a1;", "", "instances", "reused", "Lf2/o;", "operations", "", "lastOperation", "", "cause", "<init>", "(Lf2/a1;Lf2/a1;Lf2/o;ILjava/lang/Throwable;)V", "Lw60/h;", "", "e", "()Lw60/h;", "a", "Lf2/a1;", "b", "c", "Lf2/o;", "d", "I", "getMessage", "()Ljava/lang/String;", "getMessage$annotations", "()V", "message", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3887o extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a1<Object> instances;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a1<Object> reused;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final o operations;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int lastOperation;

    /* JADX INFO: renamed from: z3.o$a */
    /* JADX INFO: compiled from: PausableComposition.kt */
    @f(c = "androidx.compose.runtime.ComposePausableCompositionException$operationsSequence$1", f = "PausableComposition.kt", l = {579}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lw60/j;", "", "Ll30/j0;", "<anonymous>", "(Lw60/j;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends k implements p<j<? super String>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f91629b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f91630c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f91631d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f91632e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f91633f;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j<? super String> jVar, Continuation<? super j0> continuation) {
            return ((a) create(jVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = C3887o.this.new a(continuation);
            aVar.f91633f = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            int i11;
            j jVar;
            int i12;
            int i13;
            String str;
            int i14;
            int i15;
            Object objF = b.f();
            int i16 = this.f91632e;
            if (i16 == 0) {
                v.b(obj);
                i11 = 0;
                jVar = (j) this.f91633f;
                i12 = 0;
                i13 = 0;
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i17 = this.f91631d;
                int i18 = this.f91630c;
                int i19 = this.f91629b;
                jVar = (j) this.f91633f;
                v.b(obj);
                i12 = i18;
                i13 = i17;
                i11 = i19;
            }
            while (i11 < Math.min(C3887o.this.lastOperation + 10, C3887o.this.operations._size)) {
                int i21 = i11 + 1;
                int iE = C3887o.this.operations.e(i11);
                switch (iE) {
                    case 0:
                        str = "up";
                        break;
                    case 1:
                        int i22 = i12 + 1;
                        str = "down " + C3887o.this.instances.d(i12);
                        i12 = i22;
                        break;
                    case 2:
                        str = "remove " + C3887o.this.operations.e(i21) + ' ' + C3887o.this.operations.e(i11 + 2);
                        i21 = i11 + 3;
                        break;
                    case 3:
                        str = "move " + C3887o.this.operations.e(i21) + ' ' + C3887o.this.operations.e(i11 + 2) + ' ' + C3887o.this.operations.e(i11 + 3);
                        i21 = i11 + 4;
                        break;
                    case 4:
                        str = "clear";
                        break;
                    case 5:
                        i14 = i11 + 2;
                        i15 = i12 + 1;
                        str = "insertBottomUp " + C3887o.this.operations.e(i21) + ' ' + C3887o.this.instances.d(i12);
                        i21 = i14;
                        i12 = i15;
                        break;
                    case 6:
                        i14 = i11 + 2;
                        i15 = i12 + 1;
                        str = "insertTopDown " + C3887o.this.operations.e(i21) + ' ' + C3887o.this.instances.d(i12);
                        i21 = i14;
                        i12 = i15;
                        break;
                    case 7:
                        Object objD = C3887o.this.instances.d(i12);
                        s.g(objD, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                        i12 += 2;
                        str = "apply " + ((p) u0.f(objD, 2));
                        break;
                    case 8:
                        str = "reuse " + C3887o.this.reused.d(i13);
                        i13++;
                        break;
                    case 9:
                        str = "recompose pending";
                        break;
                    default:
                        str = "unknown op: " + iE;
                        break;
                }
                String str2 = i11 + ": " + str;
                this.f91633f = jVar;
                this.f91629b = i21;
                this.f91630c = i12;
                this.f91631d = i13;
                this.f91632e = 1;
                if (jVar.b(str2, this) == objF) {
                    return objF;
                }
                i11 = i21;
            }
            return j0.f45804a;
        }
    }

    public C3887o(a1<Object> a1Var, a1<Object> a1Var2, o oVar, int i11, Throwable th2) {
        super(th2);
        this.instances = a1Var;
        this.reused = a1Var2;
        this.operations = oVar;
        this.lastOperation = i11;
    }

    private final h<String> e() {
        return w60.k.b(new a(null));
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return r.p("\n            |Failed to execute op number " + this.lastOperation + ":\n            |" + u.C0(u.c1(w60.k.Z(e()), 50), "\n", null, null, 0, null, null, 62, null) + "\n            ", null, 1, null);
    }
}
