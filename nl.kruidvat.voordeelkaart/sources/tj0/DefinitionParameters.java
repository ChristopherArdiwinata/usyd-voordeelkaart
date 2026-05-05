package tj0;

import com.adyen.threeds2.R;
import g40.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: tj0.a, reason: from toString */
/* JADX INFO: compiled from: ParametersHolder.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\b2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\r\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\b2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0004\b\r\u0010\fJ\u001e\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\b2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\"R(\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010#\u0012\u0004\b&\u0010\u001a\u001a\u0004\b$\u0010%R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010'\u001a\u0004\b(\u0010)R\"\u0010.\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\"\"\u0004\b,\u0010-R\u0019\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010/8F¢\u0006\u0006\u001a\u0004\b0\u0010%¨\u00062"}, d2 = {"Ltj0/a;", "", "", "_values", "", "useIndexedValues", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;)V", "T", "Lg40/d;", "clazz", "c", "(Lg40/d;)Ljava/lang/Object;", "d", "", "i", "b", "(I)Ljava/lang/Object;", "h", "()Z", "value", "a", "(Ljava/lang/Object;)Ltj0/a;", "e", "Ll30/j0;", "g", "()V", "", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Ljava/util/List;", "get_values", "()Ljava/util/List;", "get_values$annotations", "Ljava/lang/Boolean;", "getUseIndexedValues", "()Ljava/lang/Boolean;", "I", "getIndex", "setIndex", "(I)V", "index", "", "f", "values", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class DefinitionParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Object> DefinitionParameters;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Boolean useIndexedValues;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int index;

    /* JADX WARN: Multi-variable type inference failed */
    public DefinitionParameters() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    private final <T> T c(d<?> clazz) {
        T next;
        Iterator<T> it = this.DefinitionParameters.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (clazz.s(next)) {
                break;
            }
        }
        if (next == null) {
            return null;
        }
        return next;
    }

    private final <T> T d(d<?> clazz) {
        Object obj = this.DefinitionParameters.get(this.index);
        T t11 = null;
        if (!clazz.s(obj)) {
            obj = null;
        }
        if (obj != null) {
            t11 = (T) obj;
        }
        if (t11 != null) {
            g();
        }
        return t11;
    }

    public final DefinitionParameters a(Object value) {
        s.i(value, "value");
        this.DefinitionParameters.add(value);
        return this;
    }

    public final <T> T b(int i11) {
        return (T) this.DefinitionParameters.get(i11);
    }

    public <T> T e(d<?> clazz) {
        s.i(clazz, "clazz");
        if (this.DefinitionParameters.isEmpty()) {
            return null;
        }
        Boolean bool = this.useIndexedValues;
        if (bool != null) {
            return s.e(bool, Boolean.TRUE) ? (T) d(clazz) : (T) c(clazz);
        }
        T t11 = (T) d(clazz);
        return t11 == null ? (T) c(clazz) : t11;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DefinitionParameters)) {
            return false;
        }
        DefinitionParameters definitionParameters = (DefinitionParameters) other;
        return s.e(f(), definitionParameters.f()) && s.e(this.useIndexedValues, definitionParameters.useIndexedValues);
    }

    public final List<Object> f() {
        return this.DefinitionParameters;
    }

    public final void g() {
        if (this.index < u.p(this.DefinitionParameters)) {
            this.index++;
        }
    }

    public final boolean h() {
        return this.DefinitionParameters.isEmpty();
    }

    public int hashCode() {
        int iHashCode = f().hashCode() * 31;
        Boolean bool = this.useIndexedValues;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "DefinitionParameters" + u.k1(this.DefinitionParameters);
    }

    public DefinitionParameters(List<Object> _values, Boolean bool) {
        s.i(_values, "_values");
        this.DefinitionParameters = _values;
        this.useIndexedValues = bool;
    }

    public /* synthetic */ DefinitionParameters(List list, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new ArrayList() : list, (i11 & 2) != 0 ? null : bool);
    }
}
