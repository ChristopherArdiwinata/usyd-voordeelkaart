package kotlin;

import com.adyen.threeds2.R;
import h5.PointerInputChange;
import h5.c;
import h5.h0;
import h5.n;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.k;
import l30.j0;
import q30.b;
import u4.e;
import z30.p;
import z30.r;

/* JADX INFO: renamed from: p2.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TransformGestureDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001aD\u0010\b\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012$\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003H\u0086@¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u000b\u001a\u00020\u0005*\u00020\n¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\r\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u000f\u001a\u00020\u0005*\u00020\n¢\u0006\u0004\b\u000f\u0010\f\u001a\u0011\u0010\u0010\u001a\u00020\u0004*\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0013\u001a\u00020\u0005*\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0015\u001a\u00020\u0004*\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lh5/h0;", "", "panZoomLock", "Lkotlin/Function4;", "Lu4/e;", "", "Ll30/j0;", "onGesture", "g", "(Lh5/h0;ZLz30/r;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh5/n;", "e", "(Lh5/n;)F", "a", "(J)F", "f", "d", "(Lh5/n;)J", "useCurrent", "c", "(Lh5/n;Z)F", "b", "(Lh5/n;Z)J", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2547g3 {

    /* JADX INFO: renamed from: p2.g3$a */
    /* JADX INFO: compiled from: TransformGestureDetector.kt */
    @f(c = "androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2", f = "TransformGestureDetector.kt", l = {R.styleable.AppCompatTheme_controlBackground, R.styleable.AppCompatTheme_dialogPreferredPadding}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Ll30/j0;", "<anonymous>", "(Lh5/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends k implements p<c, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f59600b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f59601c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f59602d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f59603e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f59604f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f59605g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f59606h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private /* synthetic */ Object f59607i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f59608j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ r<e, e, Float, Float, j0> f59609k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(boolean z11, r<? super e, ? super e, ? super Float, ? super Float, j0> rVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f59608j = z11;
            this.f59609k = rVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(c cVar, Continuation<? super j0> continuation) {
            return ((a) create(cVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f59608j, this.f59609k, continuation);
            aVar.f59607i = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0093, code lost:
        
            if (r15 == r6) goto L16;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:58:0x015f  */
        /* JADX WARN: Type inference failed for: r7v4 */
        /* JADX WARN: Type inference failed for: r7v5 */
        /* JADX WARN: Type inference failed for: r7v8 */
        /* JADX WARN: Type inference failed for: r8v12 */
        /* JADX WARN: Type inference failed for: r8v3 */
        /* JADX WARN: Type inference failed for: r8v4, types: [int] */
        /* JADX WARN: Type inference failed for: r9v16 */
        /* JADX WARN: Type inference failed for: r9v3 */
        /* JADX WARN: Type inference failed for: r9v4, types: [int] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0093 -> B:17:0x0096). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
                Method dump skipped, instruction units count: 426
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2547g3.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private static final float a(long j11) {
        if (Float.intBitsToFloat((int) (j11 >> 32)) == 0.0f && Float.intBitsToFloat((int) (j11 & 4294967295L)) == 0.0f) {
            return 0.0f;
        }
        return ((-((float) Math.atan2(Float.intBitsToFloat(r0), Float.intBitsToFloat((int) (j11 & 4294967295L))))) * 180.0f) / 3.1415927f;
    }

    public static final long b(n nVar, boolean z11) {
        long jC = e.INSTANCE.c();
        List<PointerInputChange> listC = nVar.c();
        int size = listC.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            PointerInputChange pointerInputChange = listC.get(i12);
            if (pointerInputChange.getPressed() && pointerInputChange.getPreviousPressed()) {
                jC = e.q(jC, z11 ? pointerInputChange.getPosition() : pointerInputChange.getPreviousPosition());
                i11++;
            }
        }
        return i11 == 0 ? e.INSTANCE.b() : e.h(jC, i11);
    }

    public static final float c(n nVar, boolean z11) {
        long jB = b(nVar, z11);
        float fK = 0.0f;
        if (e.j(jB, e.INSTANCE.b())) {
            return 0.0f;
        }
        List<PointerInputChange> listC = nVar.c();
        int size = listC.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            PointerInputChange pointerInputChange = listC.get(i12);
            if (pointerInputChange.getPressed() && pointerInputChange.getPreviousPressed()) {
                fK += e.k(e.p(z11 ? pointerInputChange.getPosition() : pointerInputChange.getPreviousPosition(), jB));
                i11++;
            }
        }
        return fK / i11;
    }

    public static final long d(n nVar) {
        long jB = b(nVar, true);
        e.Companion companion = e.INSTANCE;
        return e.j(jB, companion.b()) ? companion.c() : e.p(jB, b(nVar, false));
    }

    public static final float e(n nVar) {
        List<PointerInputChange> listC = nVar.c();
        int size = listC.size();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = 1;
            if (i11 >= size) {
                break;
            }
            PointerInputChange pointerInputChange = listC.get(i11);
            if (!pointerInputChange.getPreviousPressed() || !pointerInputChange.getPressed()) {
                i13 = 0;
            }
            i12 += i13;
            i11++;
        }
        if (i12 < 2) {
            return 0.0f;
        }
        long jB = b(nVar, true);
        long jB2 = b(nVar, false);
        List<PointerInputChange> listC2 = nVar.c();
        int size2 = listC2.size();
        float f11 = 0.0f;
        float f12 = 0.0f;
        for (int i14 = 0; i14 < size2; i14++) {
            PointerInputChange pointerInputChange2 = listC2.get(i14);
            if (pointerInputChange2.getPressed() && pointerInputChange2.getPreviousPressed()) {
                long position = pointerInputChange2.getPosition();
                long jP = e.p(pointerInputChange2.getPreviousPosition(), jB2);
                long jP2 = e.p(position, jB);
                float fA = a(jP2) - a(jP);
                float fK = e.k(e.q(jP2, jP)) / 2.0f;
                if (fA > 180.0f) {
                    fA -= 360.0f;
                } else if (fA < -180.0f) {
                    fA += 360.0f;
                }
                f12 += fA * fK;
                f11 += fK;
            }
        }
        if (f11 == 0.0f) {
            return 0.0f;
        }
        return f12 / f11;
    }

    public static final float f(n nVar) {
        float fC = c(nVar, true);
        float fC2 = c(nVar, false);
        if (fC == 0.0f || fC2 == 0.0f) {
            return 1.0f;
        }
        return fC / fC2;
    }

    public static final Object g(h0 h0Var, boolean z11, r<? super e, ? super e, ? super Float, ? super Float, j0> rVar, Continuation<? super j0> continuation) {
        Object objD = C2560j1.d(h0Var, new a(z11, rVar, null), continuation);
        return objD == b.f() ? objD : j0.f45804a;
    }
}
