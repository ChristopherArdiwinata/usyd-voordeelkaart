package kotlin.collections;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Collections.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a(\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001aF\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\n\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001d\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0013\u0010\u000f\u001a\u001f\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u0014\u0010\u0012\u001a'\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016\u001a%\u0010\u0017\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a%\u0010\u0019\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001d\u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001b\u0010\u000f\u001a\u001d\u0010\u001c\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u001c\u0010\u0012\u001a\u001f\u0010\u001d\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001d\u0010\u000f\u001a\u001f\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u001e\u0010\u0012\u001a\u001d\u0010\u001f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001f\u0010\u000f\u001a\u001d\u0010 \u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b \u0010\u0012\u001a\u001f\u0010!\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b!\u0010\u000f\u001a\u001f\u0010\"\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\"\u0010\u0012\u001a+\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%\u001a+\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b&\u0010'\u001a=\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\nH\u0086\bø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001a)\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\b\b\u0000\u0010\u0000*\u00020+*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001¢\u0006\u0004\b,\u0010-\u001a?\u00101\u001a\u00028\u0000\"\u0010\b\u0000\u0010/*\n\u0012\u0006\b\u0000\u0012\u00028\u00010.\"\b\b\u0001\u0010\u0000*\u00020+*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00012\u0006\u00100\u001a\u00028\u0000H\u0007¢\u0006\u0004\b1\u00102\u001a+\u00105\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106\u001a+\u00107\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b7\u0010%\u001a+\u00108\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b8\u0010'\u001a#\u00109\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b9\u0010-\u001a-\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000:*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b;\u0010-\u001a?\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001a\u0010>\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000<j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`=¢\u0006\u0004\b?\u0010@\u001a\u0017\u0010C\u001a\u00020B*\b\u0012\u0004\u0012\u00020\u00030A¢\u0006\u0004\bC\u0010D\u001a\u0017\u0010G\u001a\u00020F*\b\u0012\u0004\u0012\u00020E0A¢\u0006\u0004\bG\u0010H\u001a\u0017\u0010K\u001a\u00020J*\b\u0012\u0004\u0012\u00020I0A¢\u0006\u0004\bK\u0010L\u001a\u0017\u0010O\u001a\u00020N*\b\u0012\u0004\u0012\u00020M0A¢\u0006\u0004\bO\u0010P\u001a\u0017\u0010R\u001a\u00020Q*\b\u0012\u0004\u0012\u00020\u00060A¢\u0006\u0004\bR\u0010S\u001a\u0017\u0010V\u001a\u00020U*\b\u0012\u0004\u0012\u00020T0A¢\u0006\u0004\bV\u0010W\u001a9\u0010X\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u0010/*\n\u0012\u0006\b\u0000\u0012\u00028\u00000.*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u00100\u001a\u00028\u0001H\u0007¢\u0006\u0004\bX\u00102\u001a-\u0010[\u001a\u0012\u0012\u0004\u0012\u00028\u00000Yj\b\u0012\u0004\u0012\u00028\u0000`Z\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b[\u0010\\\u001a#\u0010]\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b]\u0010-\u001a#\u0010_\u001a\b\u0012\u0004\u0012\u00028\u00000^\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b_\u0010-\u001a#\u0010`\u001a\b\u0012\u0004\u0012\u00028\u00000^\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000A¢\u0006\u0004\b`\u0010a\u001a#\u0010c\u001a\b\u0012\u0004\u0012\u00028\u00000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bc\u0010d\u001aC\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00010\u0010\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010e*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nH\u0086\bø\u0001\u0000¢\u0006\u0004\bg\u0010*\u001a)\u0010i\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000h0\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bi\u0010j\u001a#\u0010k\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bk\u0010-\u001a4\u0010m\u001a\b\u0012\u0004\u0012\u00028\u00000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0004¢\u0006\u0004\bm\u0010n\u001a4\u0010o\u001a\b\u0012\u0004\u0012\u00028\u00000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0004¢\u0006\u0004\bo\u0010n\u001a#\u0010q\u001a\b\u0012\u0004\u0012\u00028\u00000p\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bq\u0010d\u001a4\u0010r\u001a\b\u0012\u0004\u0012\u00028\u00000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0004¢\u0006\u0004\br\u0010n\u001a7\u0010s\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\nH\u0086\bø\u0001\u0000¢\u0006\u0004\bs\u0010t\u001a\u001b\u0010u\u001a\u0004\u0018\u00010M*\b\u0012\u0004\u0012\u00020M0\u0001H\u0007¢\u0006\u0004\bu\u0010v\u001a+\u0010w\u001a\u0004\u0018\u00018\u0000\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000:*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\bw\u0010x\u001a\u001b\u0010y\u001a\u0004\u0018\u00010M*\b\u0012\u0004\u0012\u00020M0\u0001H\u0007¢\u0006\u0004\by\u0010v\u001a+\u0010z\u001a\u0004\u0018\u00018\u0000\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000:*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\bz\u0010x\u001a3\u0010|\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010{\u001a\u00020\u0006H\u0007¢\u0006\u0004\b|\u0010%\u001a.\u0010}\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b}\u0010~\u001a.\u0010\u007f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u007f\u0010~\u001a1\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000A2\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a8\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\r\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a8\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000A2\r\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001\u001aL\u0010\u0089\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010{\u001a\u00020\u00062\t\b\u0002\u0010\u0087\u0001\u001a\u00020\u00062\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u0003H\u0007¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001\u001aJ\u0010\u008c\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u008b\u00010\u0010\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010e*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001H\u0086\u0004¢\u0006\u0006\b\u008c\u0001\u0010\u0084\u0001\u001a\u0090\u0001\u0010\u0097\u0001\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u000f\b\u0001\u0010\u008f\u0001*\b0\u008d\u0001j\u0003`\u008e\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0007\u0010\u0090\u0001\u001a\u00028\u00012\n\b\u0002\u0010\u0092\u0001\u001a\u00030\u0091\u00012\n\b\u0002\u0010\u0093\u0001\u001a\u00030\u0091\u00012\n\b\u0002\u0010\u0094\u0001\u001a\u00030\u0091\u00012\t\b\u0002\u0010\u0095\u0001\u001a\u00020\u00062\n\b\u0002\u0010\u0096\u0001\u001a\u00030\u0091\u00012\u0017\b\u0002\u0010f\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u0091\u0001\u0018\u00010\nH\u0007¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001\u001au\u0010\u009a\u0001\u001a\u00030\u0099\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\b\u0002\u0010\u0092\u0001\u001a\u00030\u0091\u00012\n\b\u0002\u0010\u0093\u0001\u001a\u00030\u0091\u00012\n\b\u0002\u0010\u0094\u0001\u001a\u00030\u0091\u00012\t\b\u0002\u0010\u0095\u0001\u001a\u00020\u00062\n\b\u0002\u0010\u0096\u0001\u001a\u00030\u0091\u00012\u0017\b\u0002\u0010f\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u0091\u0001\u0018\u00010\n¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a'\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u009c\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u001c\u0010\u009f\u0001\u001a\u00020I*\b\u0012\u0004\u0012\u00020M0\u0001H\u0007¢\u0006\u0006\b\u009f\u0001\u0010 \u0001\u001a\u001c\u0010¡\u0001\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00060\u0001H\u0007¢\u0006\u0006\b¡\u0001\u0010¢\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006£\u0001"}, d2 = {"T", "", "element", "", "h0", "(Ljava/lang/Iterable;Ljava/lang/Object;)Z", "", "index", "l0", "(Ljava/lang/Iterable;I)Ljava/lang/Object;", "Lkotlin/Function1;", "defaultValue", "n0", "(Ljava/lang/Iterable;ILz30/l;)Ljava/lang/Object;", "r0", "(Ljava/lang/Iterable;)Ljava/lang/Object;", "", "s0", "(Ljava/util/List;)Ljava/lang/Object;", "t0", "u0", "v0", "(Ljava/util/List;I)Ljava/lang/Object;", "w0", "(Ljava/lang/Iterable;Ljava/lang/Object;)I", "x0", "(Ljava/util/List;Ljava/lang/Object;)I", "D0", "E0", "F0", "G0", "S0", "T0", "U0", "V0", "n", "j0", "(Ljava/lang/Iterable;I)Ljava/util/List;", "k0", "(Ljava/util/List;I)Ljava/util/List;", "predicate", "o0", "(Ljava/lang/Iterable;Lz30/l;)Ljava/util/List;", "", "p0", "(Ljava/lang/Iterable;)Ljava/util/List;", "", "C", "destination", "q0", "(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/Collection;", "Lf40/g;", "indices", "W0", "(Ljava/util/List;Lf40/g;)Ljava/util/List;", "b1", "c1", "R0", "", "X0", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "Y0", "(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;", "", "", "d1", "(Ljava/util/Collection;)[Z", "", "", "e1", "(Ljava/util/Collection;)[B", "", "", "g1", "(Ljava/util/Collection;)[D", "", "", "h1", "(Ljava/util/Collection;)[F", "", "j1", "(Ljava/util/Collection;)[I", "", "", "l1", "(Ljava/util/Collection;)[J", "f1", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "i1", "(Ljava/lang/Iterable;)Ljava/util/HashSet;", "k1", "", "m1", "n1", "(Ljava/util/Collection;)Ljava/util/List;", "", "p1", "(Ljava/lang/Iterable;)Ljava/util/Set;", "R", "transform", "H0", "Lkotlin/collections/l0;", "s1", "(Ljava/lang/Iterable;)Ljava/lang/Iterable;", "i0", "other", "y0", "(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;", "Z0", "", "o1", "q1", "d0", "(Ljava/lang/Iterable;Lz30/l;)Z", "J0", "(Ljava/lang/Iterable;)Ljava/lang/Float;", "I0", "(Ljava/lang/Iterable;)Ljava/lang/Comparable;", "L0", "K0", "size", "g0", "M0", "(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;", "O0", "Q0", "(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;", "elements", "N0", "(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;", "P0", "(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;", "step", "partialWindows", "r1", "(Ljava/lang/Iterable;IIZ)Ljava/util/List;", "Ll30/s;", "u1", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "A", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "z0", "(Ljava/lang/Iterable;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lz30/l;)Ljava/lang/Appendable;", "", "B0", "(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lz30/l;)Ljava/lang/String;", "Lw60/h;", "e0", "(Ljava/lang/Iterable;)Lw60/h;", "f0", "(Ljava/lang/Iterable;)D", "a1", "(Ljava/lang/Iterable;)I", "kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/collections/CollectionsKt")
public class g0 extends d0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"kotlin/collections/g0$a", "Lw60/h;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements w60.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f45055a;

        public a(Iterable iterable) {
            this.f45055a = iterable;
        }

        @Override // w60.h
        public Iterator<T> iterator() {
            return this.f45055a.iterator();
        }
    }

    public static final <T> String B0(Iterable<? extends T> iterable, CharSequence separator, CharSequence prefix, CharSequence postfix, int i11, CharSequence truncated, z30.l<? super T, ? extends CharSequence> lVar) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        kotlin.jvm.internal.s.i(separator, "separator");
        kotlin.jvm.internal.s.i(prefix, "prefix");
        kotlin.jvm.internal.s.i(postfix, "postfix");
        kotlin.jvm.internal.s.i(truncated, "truncated");
        return ((StringBuilder) z0(iterable, new StringBuilder(), separator, prefix, postfix, i11, truncated, lVar)).toString();
    }

    public static /* synthetic */ String C0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, z30.l lVar, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i12 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i12 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i12 & 8) != 0) {
            i11 = -1;
        }
        if ((i12 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i12 & 32) != 0) {
            lVar = null;
        }
        CharSequence charSequence5 = charSequence4;
        z30.l lVar2 = lVar;
        return B0(iterable, charSequence, charSequence2, charSequence3, i11, charSequence5, lVar2);
    }

    public static <T> T D0(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) E0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static <T> T E0(List<? extends T> list) {
        kotlin.jvm.internal.s.i(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(w.p(list));
    }

    public static <T> T F0(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(list.size() - 1);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static <T> T G0(List<? extends T> list) {
        kotlin.jvm.internal.s.i(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static <T, R> List<R> H0(Iterable<? extends T> iterable, z30.l<? super T, ? extends R> transform) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        kotlin.jvm.internal.s.i(transform, "transform");
        ArrayList arrayList = new ArrayList(x.y(iterable, 10));
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(transform.invoke(it.next()));
        }
        return arrayList;
    }

    public static <T extends Comparable<? super T>> T I0(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    public static Float J0(Iterable<Float> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, it.next().floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    public static <T extends Comparable<? super T>> T K0(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    public static Float L0(Iterable<Float> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, it.next().floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    public static <T> List<T> M0(Iterable<? extends T> iterable, T t11) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        ArrayList arrayList = new ArrayList(x.y(iterable, 10));
        boolean z11 = false;
        for (T t12 : iterable) {
            boolean z12 = true;
            if (!z11 && kotlin.jvm.internal.s.e(t12, t11)) {
                z11 = true;
                z12 = false;
            }
            if (z12) {
                arrayList.add(t12);
            }
        }
        return arrayList;
    }

    public static <T> List<T> N0(Iterable<? extends T> iterable, Iterable<? extends T> elements) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        kotlin.jvm.internal.s.i(elements, "elements");
        if (iterable instanceof Collection) {
            return P0((Collection) iterable, elements);
        }
        ArrayList arrayList = new ArrayList();
        b0.D(arrayList, iterable);
        b0.D(arrayList, elements);
        return arrayList;
    }

    public static <T> List<T> O0(Iterable<? extends T> iterable, T t11) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        if (iterable instanceof Collection) {
            return Q0((Collection) iterable, t11);
        }
        ArrayList arrayList = new ArrayList();
        b0.D(arrayList, iterable);
        arrayList.add(t11);
        return arrayList;
    }

    public static <T> List<T> P0(Collection<? extends T> collection, Iterable<? extends T> elements) {
        kotlin.jvm.internal.s.i(collection, "<this>");
        kotlin.jvm.internal.s.i(elements, "elements");
        if (!(elements instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            b0.D(arrayList, elements);
            return arrayList;
        }
        Collection collection2 = (Collection) elements;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static <T> List<T> Q0(Collection<? extends T> collection, T t11) {
        kotlin.jvm.internal.s.i(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t11);
        return arrayList;
    }

    public static <T> List<T> R0(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return k1(iterable);
        }
        List<T> listM1 = m1(iterable);
        d0.a0(listM1);
        return listM1;
    }

    public static <T> T S0(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) T0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static <T> T T0(List<? extends T> list) {
        kotlin.jvm.internal.s.i(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static <T> T U0(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return (T) list.get(0);
            }
            return null;
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    public static <T> T V0(List<? extends T> list) {
        kotlin.jvm.internal.s.i(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static <T> List<T> W0(List<? extends T> list, f40.g indices) {
        kotlin.jvm.internal.s.i(list, "<this>");
        kotlin.jvm.internal.s.i(indices, "indices");
        return indices.isEmpty() ? w.n() : k1(list.subList(indices.getStart().intValue(), indices.d().intValue() + 1));
    }

    public static <T extends Comparable<? super T>> List<T> X0(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List<T> listM1 = m1(iterable);
            a0.B(listM1);
            return listM1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return k1(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        q.O((Comparable[]) array);
        return q.f(array);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> List<T> Y0(Iterable<? extends T> iterable, Comparator<? super T> comparator) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        kotlin.jvm.internal.s.i(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List<T> listM1 = m1(iterable);
            a0.C(listM1, comparator);
            return listM1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return k1(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        q.P(array, comparator);
        return q.f(array);
    }

    public static <T> Set<T> Z0(Iterable<? extends T> iterable, Iterable<? extends T> other) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        kotlin.jvm.internal.s.i(other, "other");
        Collection collectionG = b0.G(other);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (T t11 : iterable) {
            if (!collectionG.contains(t11)) {
                linkedHashSet.add(t11);
            }
        }
        return linkedHashSet;
    }

    public static int a1(Iterable<Integer> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        Iterator<Integer> it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().intValue();
        }
        return iIntValue;
    }

    public static <T> List<T> b1(Iterable<? extends T> iterable, int i11) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return w.n();
        }
        if (iterable instanceof Collection) {
            if (i11 >= ((Collection) iterable).size()) {
                return k1(iterable);
            }
            if (i11 == 1) {
                return v.e(r0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i11);
        Iterator<? extends T> it = iterable.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i12++;
            if (i12 == i11) {
                break;
            }
        }
        return w.u(arrayList);
    }

    public static <T> List<T> c1(List<? extends T> list, int i11) {
        kotlin.jvm.internal.s.i(list, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return w.n();
        }
        int size = list.size();
        if (i11 >= size) {
            return k1(list);
        }
        if (i11 == 1) {
            return v.e(E0(list));
        }
        ArrayList arrayList = new ArrayList(i11);
        if (list instanceof RandomAccess) {
            for (int i12 = size - i11; i12 < size; i12++) {
                arrayList.add(list.get(i12));
            }
        } else {
            ListIterator<? extends T> listIterator = list.listIterator(size - i11);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static <T> boolean d0(Iterable<? extends T> iterable, z30.l<? super T, Boolean> predicate) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        kotlin.jvm.internal.s.i(predicate, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (!predicate.invoke(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static boolean[] d1(Collection<Boolean> collection) {
        kotlin.jvm.internal.s.i(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator<Boolean> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            zArr[i11] = it.next().booleanValue();
            i11++;
        }
        return zArr;
    }

    public static <T> w60.h<T> e0(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        return new a(iterable);
    }

    public static byte[] e1(Collection<Byte> collection) {
        kotlin.jvm.internal.s.i(collection, "<this>");
        byte[] bArr = new byte[collection.size()];
        Iterator<Byte> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            bArr[i11] = it.next().byteValue();
            i11++;
        }
        return bArr;
    }

    public static double f0(Iterable<Float> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        double dFloatValue = 0.0d;
        int i11 = 0;
        while (it.hasNext()) {
            dFloatValue += (double) it.next().floatValue();
            i11++;
            if (i11 < 0) {
                w.w();
            }
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return dFloatValue / ((double) i11);
    }

    public static final <T, C extends Collection<? super T>> C f1(Iterable<? extends T> iterable, C destination) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        kotlin.jvm.internal.s.i(destination, "destination");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    public static <T> List<List<T>> g0(Iterable<? extends T> iterable, int i11) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        return r1(iterable, i11, i11, true);
    }

    public static double[] g1(Collection<Double> collection) {
        kotlin.jvm.internal.s.i(collection, "<this>");
        double[] dArr = new double[collection.size()];
        Iterator<Double> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            dArr[i11] = it.next().doubleValue();
            i11++;
        }
        return dArr;
    }

    public static <T> boolean h0(Iterable<? extends T> iterable, T t11) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).contains(t11) : w0(iterable, t11) >= 0;
    }

    public static float[] h1(Collection<Float> collection) {
        kotlin.jvm.internal.s.i(collection, "<this>");
        float[] fArr = new float[collection.size()];
        Iterator<Float> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            fArr[i11] = it.next().floatValue();
            i11++;
        }
        return fArr;
    }

    public static <T> List<T> i0(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        return k1(o1(iterable));
    }

    public static <T> HashSet<T> i1(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        return (HashSet) f1(iterable, new HashSet(t0.e(x.y(iterable, 12))));
    }

    public static <T> List<T> j0(Iterable<? extends T> iterable, int i11) {
        ArrayList arrayList;
        kotlin.jvm.internal.s.i(iterable, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return k1(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i11;
            if (size <= 0) {
                return w.n();
            }
            if (size == 1) {
                return v.e(D0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i11 < size2) {
                        arrayList.add(list.get(i11));
                        i11++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i11);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i12 = 0;
        for (T t11 : iterable) {
            if (i12 >= i11) {
                arrayList.add(t11);
            } else {
                i12++;
            }
        }
        return w.u(arrayList);
    }

    public static int[] j1(Collection<Integer> collection) {
        kotlin.jvm.internal.s.i(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            iArr[i11] = it.next().intValue();
            i11++;
        }
        return iArr;
    }

    public static <T> List<T> k0(List<? extends T> list, int i11) {
        kotlin.jvm.internal.s.i(list, "<this>");
        if (i11 >= 0) {
            return b1(list, f40.k.f(list.size() - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    public static <T> List<T> k1(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return w.u(m1(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return w.n();
        }
        if (size != 1) {
            return n1(collection);
        }
        return v.e(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static <T> T l0(Iterable<? extends T> iterable, final int i11) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        return iterable instanceof List ? (T) ((List) iterable).get(i11) : (T) n0(iterable, i11, new z30.l() { // from class: kotlin.collections.f0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return g0.m0(i11, ((Integer) obj).intValue());
            }
        });
    }

    public static long[] l1(Collection<Long> collection) {
        kotlin.jvm.internal.s.i(collection, "<this>");
        long[] jArr = new long[collection.size()];
        Iterator<Long> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            jArr[i11] = it.next().longValue();
            i11++;
        }
        return jArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object m0(int i11, int i12) {
        throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + i11 + com.modiface.mfecommon.utils.h.f20778d);
    }

    public static final <T> List<T> m1(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        return iterable instanceof Collection ? n1((Collection) iterable) : (List) f1(iterable, new ArrayList());
    }

    public static final <T> T n0(Iterable<? extends T> iterable, int i11, z30.l<? super Integer, ? extends T> defaultValue) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        kotlin.jvm.internal.s.i(defaultValue, "defaultValue");
        if (iterable instanceof List) {
            List list = (List) iterable;
            return (i11 < 0 || i11 >= list.size()) ? defaultValue.invoke(Integer.valueOf(i11)) : (T) list.get(i11);
        }
        if (i11 < 0) {
            return defaultValue.invoke(Integer.valueOf(i11));
        }
        int i12 = 0;
        for (T t11 : iterable) {
            int i13 = i12 + 1;
            if (i11 == i12) {
                return t11;
            }
            i12 = i13;
        }
        return defaultValue.invoke(Integer.valueOf(i11));
    }

    public static <T> List<T> n1(Collection<? extends T> collection) {
        kotlin.jvm.internal.s.i(collection, "<this>");
        return new ArrayList(collection);
    }

    public static <T> List<T> o0(Iterable<? extends T> iterable, z30.l<? super T, Boolean> predicate) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        kotlin.jvm.internal.s.i(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t11 : iterable) {
            if (predicate.invoke(t11).booleanValue()) {
                arrayList.add(t11);
            }
        }
        return arrayList;
    }

    public static <T> Set<T> o1(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) f1(iterable, new LinkedHashSet());
    }

    public static <T> List<T> p0(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        return (List) q0(iterable, new ArrayList());
    }

    public static <T> Set<T> p1(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return c1.h((Set) f1(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return c1.d();
        }
        if (size != 1) {
            return (Set) f1(iterable, new LinkedHashSet(t0.e(collection.size())));
        }
        return b1.c(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static final <C extends Collection<? super T>, T> C q0(Iterable<? extends T> iterable, C destination) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        kotlin.jvm.internal.s.i(destination, "destination");
        for (T t11 : iterable) {
            if (t11 != null) {
                destination.add(t11);
            }
        }
        return destination;
    }

    public static <T> Set<T> q1(Iterable<? extends T> iterable, Iterable<? extends T> other) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        kotlin.jvm.internal.s.i(other, "other");
        Set<T> setO1 = o1(iterable);
        b0.D(setO1, other);
        return setO1;
    }

    public static <T> T r0(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) s0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static final <T> List<List<T>> r1(Iterable<? extends T> iterable, int i11, int i12, boolean z11) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        e1.a(i11, i12);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator itB = e1.b(iterable.iterator(), i11, i12, z11, false);
            while (itB.hasNext()) {
                arrayList.add((List) itB.next());
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i12) + (size % i12 == 0 ? 0 : 1));
        int i13 = 0;
        while (i13 >= 0 && i13 < size) {
            int iJ = f40.k.j(i11, size - i13);
            if (iJ < i11 && !z11) {
                return arrayList2;
            }
            ArrayList arrayList3 = new ArrayList(iJ);
            for (int i14 = 0; i14 < iJ; i14++) {
                arrayList3.add(list.get(i14 + i13));
            }
            arrayList2.add(arrayList3);
            i13 += i12;
        }
        return arrayList2;
    }

    public static <T> T s0(List<? extends T> list) {
        kotlin.jvm.internal.s.i(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static <T> Iterable<IndexedValue<T>> s1(final Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        return new m0(new z30.a() { // from class: kotlin.collections.e0
            @Override // z30.a
            public final Object invoke() {
                return g0.t1(iterable);
            }
        });
    }

    public static <T> T t0(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(0);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator t1(Iterable iterable) {
        return iterable.iterator();
    }

    public static <T> T u0(List<? extends T> list) {
        kotlin.jvm.internal.s.i(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static <T, R> List<l30.s<T, R>> u1(Iterable<? extends T> iterable, Iterable<? extends R> other) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        kotlin.jvm.internal.s.i(other, "other");
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends R> it2 = other.iterator();
        ArrayList arrayList = new ArrayList(Math.min(x.y(iterable, 10), x.y(other, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(l30.z.a(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static <T> T v0(List<? extends T> list, int i11) {
        kotlin.jvm.internal.s.i(list, "<this>");
        if (i11 < 0 || i11 >= list.size()) {
            return null;
        }
        return list.get(i11);
    }

    public static <T> int w0(Iterable<? extends T> iterable, T t11) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(t11);
        }
        int i11 = 0;
        for (T t12 : iterable) {
            if (i11 < 0) {
                w.x();
            }
            if (kotlin.jvm.internal.s.e(t11, t12)) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public static <T> int x0(List<? extends T> list, T t11) {
        kotlin.jvm.internal.s.i(list, "<this>");
        return list.indexOf(t11);
    }

    public static <T> Set<T> y0(Iterable<? extends T> iterable, Iterable<? extends T> other) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        kotlin.jvm.internal.s.i(other, "other");
        Collection collectionG = b0.G(other);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (T t11 : iterable) {
            if (collectionG.contains(t11)) {
                linkedHashSet.add(t11);
            }
        }
        return linkedHashSet;
    }

    public static final <T, A extends Appendable> A z0(Iterable<? extends T> iterable, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i11, CharSequence truncated, z30.l<? super T, ? extends CharSequence> lVar) throws IOException {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        kotlin.jvm.internal.s.i(buffer, "buffer");
        kotlin.jvm.internal.s.i(separator, "separator");
        kotlin.jvm.internal.s.i(prefix, "prefix");
        kotlin.jvm.internal.s.i(postfix, "postfix");
        kotlin.jvm.internal.s.i(truncated, "truncated");
        buffer.append(prefix);
        int i12 = 0;
        for (T t11 : iterable) {
            i12++;
            if (i12 > 1) {
                buffer.append(separator);
            }
            if (i11 >= 0 && i12 > i11) {
                break;
            }
            x60.r.a(buffer, t11, lVar);
        }
        if (i11 >= 0 && i12 > i11) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }
}
