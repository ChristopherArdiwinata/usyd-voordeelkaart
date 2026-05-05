package w70;

import com.adyen.threeds2.R;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: NullableSerializer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u000e\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0011\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010&\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\rR \u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010(\u001a\u0004\b\u001f\u0010)R\u0014\u0010,\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010+R\u0014\u00100\u001a\u00020-8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\b8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b1\u0010+R\u0014\u00104\u001a\u00020\u000e8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b3\u0010\u0010R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"Lw70/p2;", "Lu70/f;", "Lw70/n;", "original", "<init>", "(Lu70/f;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "index", "e", "(I)Ljava/lang/String;", "name", "c", "(Ljava/lang/String;)I", "", "", "f", "(I)Ljava/util/List;", "g", "(I)Lu70/f;", "j", "(I)Z", "a", "Lu70/f;", "k", "()Lu70/f;", "b", "Ljava/lang/String;", "i", "serialName", "", "Ljava/util/Set;", "()Ljava/util/Set;", "serialNames", "()Z", "isNullable", "Lu70/l;", "getKind", "()Lu70/l;", "kind", "h", "isInline", "d", "elementsCount", "getAnnotations", "()Ljava/util/List;", "annotations", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p2 implements u70.f, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final u70.f original;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String serialName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Set<String> serialNames;

    public p2(u70.f original) {
        kotlin.jvm.internal.s.i(original, "original");
        this.original = original;
        this.serialName = original.getSerialName() + '?';
        this.serialNames = a2.a(original);
    }

    @Override // w70.n
    public Set<String> a() {
        return this.serialNames;
    }

    @Override // u70.f
    public boolean b() {
        return true;
    }

    @Override // u70.f
    public int c(String name) {
        kotlin.jvm.internal.s.i(name, "name");
        return this.original.c(name);
    }

    @Override // u70.f
    /* JADX INFO: renamed from: d */
    public int getElementsCount() {
        return this.original.getElementsCount();
    }

    @Override // u70.f
    public String e(int index) {
        return this.original.e(index);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof p2) && kotlin.jvm.internal.s.e(this.original, ((p2) other).original);
    }

    @Override // u70.f
    public List<Annotation> f(int index) {
        return this.original.f(index);
    }

    @Override // u70.f
    public u70.f g(int index) {
        return this.original.g(index);
    }

    @Override // u70.f
    public List<Annotation> getAnnotations() {
        return this.original.getAnnotations();
    }

    @Override // u70.f
    public u70.l getKind() {
        return this.original.getKind();
    }

    @Override // u70.f
    public boolean h() {
        return this.original.h();
    }

    public int hashCode() {
        return this.original.hashCode() * 31;
    }

    @Override // u70.f
    /* JADX INFO: renamed from: i, reason: from getter */
    public String getSerialName() {
        return this.serialName;
    }

    @Override // u70.f
    public boolean j(int index) {
        return this.original.j(index);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final u70.f getOriginal() {
        return this.original;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.original);
        sb2.append('?');
        return sb2.toString();
    }
}
