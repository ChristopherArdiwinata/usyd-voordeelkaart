package la;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: TransitionValues.java */
/* JADX INFO: loaded from: classes3.dex */
public class y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f47202b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f47201a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList<l> f47203c = new ArrayList<>();

    @Deprecated
    public y() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f47202b == yVar.f47202b && this.f47201a.equals(yVar.f47201a);
    }

    public int hashCode() {
        return (this.f47202b.hashCode() * 31) + this.f47201a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f47202b + "\n") + "    values:";
        for (String str2 : this.f47201a.keySet()) {
            str = str + "    " + str2 + ": " + this.f47201a.get(str2) + "\n";
        }
        return str;
    }

    public y(View view) {
        this.f47202b = view;
    }
}
