package oj0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import org.koin.core.error.InstanceCreationException;
import tj0.DefinitionParameters;

/* JADX INFO: compiled from: InstanceFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 \n*\u0004\b\u0000\u0010\u00012\u00060\u0002j\u0002`\u0003:\u0001\fB\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u000bR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Loj0/b;", "T", "", "Lorg/koin/mp/Lockable;", "Lmj0/b;", "beanDefinition", "<init>", "(Lmj0/b;)V", "Loj0/d;", "context", "b", "(Loj0/d;)Ljava/lang/Object;", "a", "Lmj0/b;", "c", "()Lmj0/b;", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final mj0.b<T> beanDefinition;

    public b(mj0.b<T> beanDefinition) {
        s.i(beanDefinition, "beanDefinition");
        this.beanDefinition = beanDefinition;
    }

    public T a(d context) throws InstanceCreationException {
        s.i(context, "context");
        context.getLogger().a("| (+) '" + this.beanDefinition + '\'');
        try {
            DefinitionParameters definitionParametersD = context.getParameters();
            if (definitionParametersD == null) {
                definitionParametersD = tj0.b.a();
            }
            return this.beanDefinition.c().invoke(context.getScope(), definitionParametersD);
        } catch (Exception e11) {
            String strE = ck0.b.f13105a.e(e11);
            context.getLogger().c("* Instance creation error : could not create instance for '" + this.beanDefinition + "': " + strE);
            throw new InstanceCreationException("Could not create instance for '" + this.beanDefinition + '\'', e11);
        }
    }

    public abstract T b(d context);

    public final mj0.b<T> c() {
        return this.beanDefinition;
    }
}
