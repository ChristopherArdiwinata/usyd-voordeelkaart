package h5;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: PointerInputEventProcessor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lh5/d0;", "", "Ln5/j0;", "root", "<init>", "(Ln5/j0;)V", "Lh5/b0;", "pointerEvent", "Lh5/n0;", "positionCalculator", "", "isInBounds", "Lh5/o0;", "b", "(Lh5/b0;Lh5/n0;Z)I", "Ll30/j0;", "c", "()V", "a", "Ln5/j0;", "getRoot", "()Ln5/j0;", "Lh5/e;", "Lh5/e;", "hitPathTracker", "Lh5/a0;", "Lh5/a0;", "pointerInputChangeEventProducer", "Ln5/w;", "d", "Ln5/w;", "hitResult", "e", "Z", "isProcessing", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final n5.j0 root;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final e hitPathTracker;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final a0 pointerInputChangeEventProducer = new a0();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final n5.w hitResult = new n5.w();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isProcessing;

    public d0(n5.j0 j0Var) {
        this.root = j0Var;
        this.hitPathTracker = new e(j0Var.D());
    }

    public final void a() {
        this.hitPathTracker.c();
    }

    public final int b(b0 pointerEvent, n0 positionCalculator, boolean isInBounds) {
        boolean z11;
        boolean z12;
        if (this.isProcessing) {
            return e0.a(false, false, false);
        }
        boolean z13 = true;
        try {
            this.isProcessing = true;
            g gVarB = this.pointerInputChangeEventProducer.b(pointerEvent, positionCalculator);
            int iN = gVarB.b().n();
            for (int i11 = 0; i11 < iN; i11++) {
                PointerInputChange pointerInputChangeO = gVarB.b().o(i11);
                if (!pointerInputChangeO.getPressed() && !pointerInputChangeO.getPreviousPressed()) {
                }
                z11 = false;
                break;
            }
            z11 = true;
            int iN2 = gVarB.b().n();
            for (int i12 = 0; i12 < iN2; i12++) {
                PointerInputChange pointerInputChangeO2 = gVarB.b().o(i12);
                if (z11 || o.b(pointerInputChangeO2)) {
                    n5.j0.M0(this.root, pointerInputChangeO2.getPosition(), this.hitResult, pointerInputChangeO2.getType(), false, 8, null);
                    if (!this.hitResult.isEmpty()) {
                        this.hitPathTracker.b(pointerInputChangeO2.getId(), this.hitResult, o.b(pointerInputChangeO2));
                        this.hitResult.clear();
                    }
                }
            }
            boolean zD = this.hitPathTracker.d(gVarB, isInBounds);
            if (gVarB.getSuppressMovementConsumption()) {
                z12 = false;
            } else {
                int iN3 = gVarB.b().n();
                for (int i13 = 0; i13 < iN3; i13++) {
                    PointerInputChange pointerInputChangeO3 = gVarB.b().o(i13);
                    if (o.k(pointerInputChangeO3) && pointerInputChangeO3.p()) {
                        z12 = true;
                        break;
                    }
                }
                z12 = false;
            }
            int iN4 = gVarB.b().n();
            int i14 = 0;
            while (true) {
                if (i14 >= iN4) {
                    z13 = false;
                    break;
                }
                if (gVarB.b().o(i14).p()) {
                    break;
                }
                i14++;
            }
            int iA = e0.a(zD, z12, z13);
            this.isProcessing = false;
            return iA;
        } catch (Throwable th2) {
            this.isProcessing = false;
            throw th2;
        }
    }

    public final void c() {
        if (this.isProcessing) {
            return;
        }
        this.pointerInputChangeEventProducer.a();
        this.hitPathTracker.e();
    }
}
