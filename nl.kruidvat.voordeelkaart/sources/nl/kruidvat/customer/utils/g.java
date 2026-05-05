package nl.kruidvat.customer.utils;

import android.media.Image;
import androidx.camera.core.g;
import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: BarcodeAnalyzer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lnl/kruidvat/customer/utils/g;", "Landroidx/camera/core/g$a;", "Lkotlin/Function1;", "", "Ll30/j0;", "onResult", "<init>", "(Lz30/l;)V", "Landroidx/camera/core/o;", "imageProxy", "b", "(Landroidx/camera/core/o;)V", "a", "Lz30/l;", "Ltx/a;", "Ltx/a;", "scanner", "Ljava/util/concurrent/atomic/AtomicBoolean;", "c", "Ljava/util/concurrent/atomic/AtomicBoolean;", "skipProcessing", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g implements g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.l<String, l30.j0> onResult;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final tx.a scanner;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean skipProcessing;

    /* JADX WARN: Multi-variable type inference failed */
    public g(z30.l<? super String, l30.j0> onResult) {
        kotlin.jvm.internal.s.i(onResult, "onResult");
        this.onResult = onResult;
        tx.a aVarA = tx.c.a();
        kotlin.jvm.internal.s.h(aVarA, "getClient(...)");
        this.scanner = aVarA;
        this.skipProcessing = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(g gVar, List list) {
        String strC;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    strC = null;
                    break;
                }
                strC = ((ux.a) it.next()).c();
                if (strC != null) {
                    break;
                }
            }
            if (strC != null) {
                gVar.onResult.invoke(strC);
            }
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(z30.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(g gVar, androidx.camera.core.o oVar, sr.j it) {
        kotlin.jvm.internal.s.i(it, "it");
        gVar.skipProcessing.set(false);
        oVar.close();
    }

    @Override // androidx.camera.core.g.a
    public void b(final androidx.camera.core.o imageProxy) {
        Image imageY;
        kotlin.jvm.internal.s.i(imageProxy, "imageProxy");
        if (!this.skipProcessing.compareAndSet(false, true) || (imageY = imageProxy.y()) == null) {
            return;
        }
        sr.j<List<ux.a>> jVarK1 = this.scanner.k1(xx.a.a(imageY, imageProxy.v1().e()));
        final z30.l lVar = new z30.l() { // from class: nl.kruidvat.customer.utils.d
            @Override // z30.l
            public final Object invoke(Object obj) {
                return g.f(this.f54838a, (List) obj);
            }
        };
        jVarK1.h(new sr.g() { // from class: nl.kruidvat.customer.utils.e
            @Override // sr.g
            public final void a(Object obj) {
                g.g(lVar, obj);
            }
        }).d(new sr.e() { // from class: nl.kruidvat.customer.utils.f
            @Override // sr.e
            public final void a(sr.j jVar) {
                g.h(this.f54845a, imageProxy, jVar);
            }
        });
    }
}
