package wi0;

import com.adyen.checkout.components.core.Address;
import java.util.Iterator;

/* JADX INFO: compiled from: BaseDescription.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class a implements b {
    private b f(String str, String str2, String str3, Iterator<? extends c> it) {
        d(str);
        boolean z11 = false;
        while (it.hasNext()) {
            if (z11) {
                d(str2);
            }
            e(it.next());
            z11 = true;
        }
        d(str3);
        return this;
    }

    private <T> b g(String str, String str2, String str3, Iterator<T> it) {
        return f(str, str2, str3, new xi0.c(it));
    }

    private String h(Object obj) {
        try {
            return String.valueOf(obj);
        } catch (Exception unused) {
            return obj.getClass().getName() + "@" + Integer.toHexString(obj.hashCode());
        }
    }

    private void i(char c11) {
        if (c11 == '\t') {
            d("\\t");
            return;
        }
        if (c11 == '\n') {
            d("\\n");
            return;
        }
        if (c11 == '\r') {
            d("\\r");
        } else if (c11 != '\"') {
            c(c11);
        } else {
            d("\\\"");
        }
    }

    private void j(String str) {
        c('\"');
        for (int i11 = 0; i11 < str.length(); i11++) {
            i(str.charAt(i11));
        }
        c('\"');
    }

    @Override // wi0.b
    public b a(String str) {
        d(str);
        return this;
    }

    @Override // wi0.b
    public b b(Object obj) {
        if (obj == null) {
            d(Address.ADDRESS_NULL_PLACEHOLDER);
            return this;
        }
        if (obj instanceof String) {
            j((String) obj);
            return this;
        }
        if (obj instanceof Character) {
            c('\"');
            i(((Character) obj).charValue());
            c('\"');
            return this;
        }
        if (obj instanceof Short) {
            c('<');
            d(h(obj));
            d("s>");
            return this;
        }
        if (obj instanceof Long) {
            c('<');
            d(h(obj));
            d("L>");
            return this;
        }
        if (obj instanceof Float) {
            c('<');
            d(h(obj));
            d("F>");
            return this;
        }
        if (obj.getClass().isArray()) {
            g("[", ", ", "]", new xi0.a(obj));
            return this;
        }
        c('<');
        d(h(obj));
        c('>');
        return this;
    }

    protected abstract void c(char c11);

    protected abstract void d(String str);

    public b e(c cVar) {
        cVar.a(this);
        return this;
    }
}
