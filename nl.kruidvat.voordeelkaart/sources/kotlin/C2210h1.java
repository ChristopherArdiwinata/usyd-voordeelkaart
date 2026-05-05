package kotlin;

import com.adyen.threeds2.R;
import i2.h0;
import kotlin.Metadata;
import l30.j0;
import l6.s;
import n5.z0;
import o4.e;
import z30.p;

/* JADX INFO: renamed from: h2.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimationModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R+\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lh2/h1;", "Ln5/z0;", "Lh2/i1;", "Li2/h0;", "Ll6/s;", "animationSpec", "Lo4/e;", "alignment", "Lkotlin/Function2;", "Ll30/j0;", "finishedListener", "<init>", "(Li2/h0;Lo4/e;Lz30/p;)V", "c", "()Lh2/i1;", "node", "g", "(Lh2/i1;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Li2/h0;", "getAnimationSpec", "()Li2/h0;", "e", "Lo4/e;", "getAlignment", "()Lo4/e;", "f", "Lz30/p;", "getFinishedListener", "()Lz30/p;", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2210h1 extends z0<C2213i1> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final h0<s> animationSpec;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final e alignment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p<s, s, j0> finishedListener;

    /* JADX WARN: Multi-variable type inference failed */
    public C2210h1(h0<s> h0Var, e eVar, p<? super s, ? super s, j0> pVar) {
        this.animationSpec = h0Var;
        this.alignment = eVar;
        this.finishedListener = pVar;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C2213i1 a() {
        return new C2213i1(this.animationSpec, this.alignment, this.finishedListener);
    }

    public boolean equals(Object other) {
        if (!(other instanceof C2210h1)) {
            return false;
        }
        C2210h1 c2210h1 = (C2210h1) other;
        return kotlin.jvm.internal.s.e(c2210h1.animationSpec, this.animationSpec) && c2210h1.finishedListener == this.finishedListener && kotlin.jvm.internal.s.e(c2210h1.alignment, this.alignment);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(C2213i1 node) {
        node.g3(this.animationSpec);
        node.h3(this.finishedListener);
        node.e3(this.alignment);
    }

    public int hashCode() {
        int iHashCode = ((this.animationSpec.hashCode() * 31) + this.alignment.hashCode()) * 31;
        p<s, s, j0> pVar = this.finishedListener;
        return iHashCode + (pVar != null ? pVar.hashCode() : 0);
    }
}
