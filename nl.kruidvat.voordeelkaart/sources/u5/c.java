package u5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import n5.z0;

/* JADX INFO: compiled from: SemanticsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lu5/c;", "Ln5/z0;", "Lu5/f;", "Lu5/v;", "Lkotlin/Function1;", "Lu5/i0;", "Ll30/j0;", "properties", "<init>", "(Lz30/l;)V", "c", "()Lu5/f;", "node", "g", "(Lu5/f;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Lz30/l;", "getProperties", "()Lz30/l;", "Lu5/q;", "i", "()Lu5/q;", "semanticsConfiguration", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c extends z0<f> implements v {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final z30.l<i0, l30.j0> properties;

    /* JADX WARN: Multi-variable type inference failed */
    public c(z30.l<? super i0, l30.j0> lVar) {
        this.properties = lVar;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public f a() {
        return new f(false, true, this.properties);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof c) && this.properties == ((c) other).properties;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(f node) {
        node.a3(this.properties);
    }

    public int hashCode() {
        return this.properties.hashCode();
    }

    @Override // u5.v
    public q i() {
        q qVar = new q();
        qVar.t(false);
        qVar.r(true);
        this.properties.invoke(qVar);
        return qVar;
    }
}
