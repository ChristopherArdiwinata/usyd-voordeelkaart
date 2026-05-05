package r4;

import android.view.DragEvent;
import android.view.View;
import com.adyen.threeds2.R;
import java.util.Iterator;
import kotlin.Metadata;
import l30.j0;
import n5.z0;
import o4.m;
import u4.k;
import z30.l;
import z30.q;

/* JADX INFO: compiled from: AndroidDragAndDropManager.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012*\u0010\n\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R8\u0010\n\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\t0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010%\u001a\u00020!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$¨\u0006&"}, d2 = {"Lr4/a;", "Landroid/view/View$OnDragListener;", "Lr4/d;", "Lkotlin/Function3;", "Lr4/h;", "Lu4/k;", "Lkotlin/Function1;", "Lx4/f;", "Ll30/j0;", "", "startDrag", "<init>", "(Lz30/q;)V", "Landroid/view/View;", "view", "Landroid/view/DragEvent;", "event", "onDrag", "(Landroid/view/View;Landroid/view/DragEvent;)Z", "Lr4/g;", "target", "b", "(Lr4/g;)V", "a", "(Lr4/g;)Z", "Lz30/q;", "Lr4/e;", "Lr4/e;", "rootDragAndDropNode", "Lf2/b;", "c", "Lf2/b;", "interestedTargets", "Lo4/m;", "d", "Lo4/m;", "()Lo4/m;", "modifier", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements View.OnDragListener, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final q<h, k, l<? super x4.f, j0>, Boolean> startDrag;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final e rootDragAndDropNode = new e(null, null, 3, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f2.b<g> interestedTargets = new f2.b<>(0, 1, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m modifier = new C1002a();

    /* JADX WARN: Multi-variable type inference failed */
    public a(q<? super h, ? super k, ? super l<? super x4.f, j0>, Boolean> qVar) {
        this.startDrag = qVar;
    }

    @Override // r4.d
    public boolean a(g target) {
        return this.interestedTargets.contains(target);
    }

    @Override // r4.d
    public void b(g target) {
        this.interestedTargets.add(target);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public m getModifier() {
        return this.modifier;
    }

    @Override // android.view.View.OnDragListener
    public boolean onDrag(View view, DragEvent event) {
        c cVar = new c(event);
        switch (event.getAction()) {
            case 1:
                boolean zZ2 = this.rootDragAndDropNode.Z2(cVar);
                Iterator<g> it = this.interestedTargets.iterator();
                while (it.hasNext()) {
                    it.next().T(cVar);
                }
                break;
            case 2:
                this.rootDragAndDropNode.Y(cVar);
                break;
            case 4:
                this.rootDragAndDropNode.B0(cVar);
                this.interestedTargets.clear();
                break;
            case 5:
                this.rootDragAndDropNode.w0(cVar);
                break;
            case 6:
                this.rootDragAndDropNode.F0(cVar);
                break;
        }
        return false;
    }

    /* JADX INFO: renamed from: r4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidDragAndDropManager.android.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"r4/a$a", "Ln5/z0;", "Lr4/e;", "c", "()Lr4/e;", "node", "Ll30/j0;", "g", "(Lr4/e;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C1002a extends z0<e> {
        C1002a() {
        }

        @Override // n5.z0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public e a() {
            return a.this.rootDragAndDropNode;
        }

        public boolean equals(Object other) {
            return other == this;
        }

        public int hashCode() {
            return a.this.rootDragAndDropNode.hashCode();
        }

        @Override // n5.z0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void b(e node) {
        }
    }
}
