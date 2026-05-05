package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleListPlatformWrapper.java */
/* JADX INFO: loaded from: classes.dex */
final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocaleList f6470a;

    b(Object obj) {
        this.f6470a = (LocaleList) obj;
    }

    @Override // androidx.core.os.a
    public String a() {
        return this.f6470a.toLanguageTags();
    }

    @Override // androidx.core.os.a
    public Object b() {
        return this.f6470a;
    }

    public boolean equals(Object obj) {
        return this.f6470a.equals(((a) obj).b());
    }

    @Override // androidx.core.os.a
    public Locale get(int i11) {
        return this.f6470a.get(i11);
    }

    public int hashCode() {
        return this.f6470a.hashCode();
    }

    @Override // androidx.core.os.a
    public boolean isEmpty() {
        return this.f6470a.isEmpty();
    }

    @Override // androidx.core.os.a
    public int size() {
        return this.f6470a.size();
    }

    public String toString() {
        return this.f6470a.toString();
    }
}
