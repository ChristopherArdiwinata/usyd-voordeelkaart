package kotlin.collections;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Arrays.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000ð\u0001\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0002\b\u001d\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0005\n\u0002\u0010\u000f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0013\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a*\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\b\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\f\u001a\u00020\u0003*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001c\u0010\u0010\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000fH\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001c\u0010\u0014\u001a\u00020\u0003*\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001c\u0010\u0018\u001a\u00020\u0003*\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u0017H\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001a\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0011\u0010\u001c\u001a\u00020\u000f*\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001d\u001a!\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001e\u0010\u001b\u001a\u0013\u0010!\u001a\u0004\u0018\u00010 *\u00020\u001f¢\u0006\u0004\b!\u0010\"\u001a)\u0010$\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010#\u001a\u00020\u000f¢\u0006\u0004\b$\u0010%\u001a\u001b\u0010&\u001a\u0004\u0018\u00010\u000f*\u00020\u000e2\u0006\u0010#\u001a\u00020\u000f¢\u0006\u0004\b&\u0010'\u001a'\u0010(\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b(\u0010)\u001a\u0019\u0010*\u001a\u00020\u000f*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0007¢\u0006\u0004\b*\u0010+\u001a\u0019\u0010,\u001a\u00020\u000f*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u000b¢\u0006\u0004\b,\u0010-\u001a\u0019\u0010.\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000f¢\u0006\u0004\b.\u0010/\u001a\u0019\u00100\u001a\u00020\u000f*\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0013¢\u0006\u0004\b0\u00101\u001a\u0019\u00102\u001a\u00020\u000f*\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u0017¢\u0006\u0004\b2\u00103\u001a\u001f\u00104\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b4\u0010\u001b\u001a'\u00105\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b5\u0010)\u001a\u0019\u00106\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000f¢\u0006\u0004\b6\u0010/\u001a!\u00107\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b7\u0010\u001b\u001a\u0013\u00108\u001a\u0004\u0018\u00010 *\u00020\u001f¢\u0006\u0004\b8\u0010\"\u001a\u001f\u00109\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b9\u0010\u001b\u001a\u0011\u0010:\u001a\u00020\u0017*\u00020\u0016¢\u0006\u0004\b:\u0010;\u001a!\u0010<\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b<\u0010\u001b\u001a-\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010=\u001a\u00020\u000f¢\u0006\u0004\b?\u0010@\u001a+\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000>\"\b\b\u0000\u0010\u0000*\u00020A*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0001¢\u0006\u0004\bB\u0010C\u001aA\u0010G\u001a\u00028\u0000\"\u0010\b\u0000\u0010E*\n\u0012\u0006\b\u0000\u0012\u00028\u00010D\"\b\b\u0001\u0010\u0000*\u00020A*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00010\u00012\u0006\u0010F\u001a\u00028\u0000H\u0007¢\u0006\u0004\bG\u0010H\u001a-\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000>\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010=\u001a\u00020\u000f¢\u0006\u0004\bI\u0010@\u001a/\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000>\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000J*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bK\u0010L\u001a-\u0010M\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000J*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bM\u0010N\u001aC\u0010R\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u0010Q\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Oj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`P¢\u0006\u0004\bR\u0010S\u001aA\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000>\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u0010Q\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Oj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`P¢\u0006\u0004\bT\u0010U\u001a;\u0010V\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u0010E*\n\u0012\u0006\b\u0000\u0012\u00028\u00000D*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010F\u001a\u00028\u0001H\u0007¢\u0006\u0004\bV\u0010H\u001a%\u0010W\u001a\b\u0012\u0004\u0012\u00028\u00000>\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bW\u0010C\u001a\u0017\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00070>*\u00020\u0006¢\u0006\u0004\bX\u0010Y\u001a\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u000b0>*\u00020\n¢\u0006\u0004\bZ\u0010[\u001a\u0017\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u000f0>*\u00020\u000e¢\u0006\u0004\b\\\u0010]\u001a\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00130>*\u00020\u0012¢\u0006\u0004\b^\u0010_\u001a\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020 0>*\u00020\u001f¢\u0006\u0004\b`\u0010a\u001a\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020c0>*\u00020b¢\u0006\u0004\bd\u0010e\u001a\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00030>*\u00020f¢\u0006\u0004\bg\u0010h\u001a\u0017\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00170>*\u00020\u0016¢\u0006\u0004\bi\u0010j\u001a%\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00000k\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bl\u0010C\u001a\u0017\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00070k*\u00020\u0006¢\u0006\u0004\bm\u0010Y\u001a\u0017\u0010n\u001a\b\u0012\u0004\u0012\u00020\u000b0k*\u00020\n¢\u0006\u0004\bn\u0010[\u001a\u0017\u0010o\u001a\b\u0012\u0004\u0012\u00020\u000f0k*\u00020\u000e¢\u0006\u0004\bo\u0010]\u001a\u0017\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00130k*\u00020\u0012¢\u0006\u0004\bp\u0010_\u001a\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020 0k*\u00020\u001f¢\u0006\u0004\bq\u0010a\u001a\u0017\u0010r\u001a\b\u0012\u0004\u0012\u00020c0k*\u00020b¢\u0006\u0004\br\u0010e\u001a\u0017\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00030k*\u00020f¢\u0006\u0004\bs\u0010h\u001a\u0017\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00170k*\u00020\u0016¢\u0006\u0004\bt\u0010j\u001a%\u0010v\u001a\b\u0012\u0004\u0012\u00028\u00000u\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bv\u0010w\u001a+\u0010z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000y0x\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bz\u0010{\u001a\u0015\u0010|\u001a\u0004\u0018\u00010\u000f*\u00020\u000eH\u0007¢\u0006\u0004\b|\u0010}\u001a\u0015\u0010~\u001a\u0004\u0018\u00010\u000f*\u00020\u000eH\u0007¢\u0006\u0004\b~\u0010}\u001a*\u0010\u007f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\b\b\u0000\u0010\u0000*\u00020A*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001¢\u0006\u0005\b\u007f\u0010\u0080\u0001\u001aP\u0010\u0084\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0083\u00010>\"\u0004\b\u0000\u0010\u0000\"\u0005\b\u0001\u0010\u0081\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u000f\u0010\u0082\u0001\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00010\u0001H\u0086\u0004¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001\u001aN\u0010\u0086\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0083\u00010>\"\u0004\b\u0000\u0010\u0000\"\u0005\b\u0001\u0010\u0081\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\r\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00028\u00010xH\u0086\u0004¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0094\u0001\u0010\u0094\u0001\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u000f\b\u0001\u0010\u008a\u0001*\b0\u0088\u0001j\u0003`\u0089\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0007\u0010\u008b\u0001\u001a\u00028\u00012\n\b\u0002\u0010\u008d\u0001\u001a\u00030\u008c\u00012\n\b\u0002\u0010\u008e\u0001\u001a\u00030\u008c\u00012\n\b\u0002\u0010\u008f\u0001\u001a\u00030\u008c\u00012\t\b\u0002\u0010\u0090\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0091\u0001\u001a\u00030\u008c\u00012\u0019\b\u0002\u0010\u0093\u0001\u001a\u0012\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u008c\u0001\u0018\u00010\u0092\u0001H\u0007¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0086\u0001\u0010\u0096\u0001\u001a\u00028\u0000\"\u000f\b\u0000\u0010\u008a\u0001*\b0\u0088\u0001j\u0003`\u0089\u0001*\u00020\u00062\u0007\u0010\u008b\u0001\u001a\u00028\u00002\n\b\u0002\u0010\u008d\u0001\u001a\u00030\u008c\u00012\n\b\u0002\u0010\u008e\u0001\u001a\u00030\u008c\u00012\n\b\u0002\u0010\u008f\u0001\u001a\u00030\u008c\u00012\t\b\u0002\u0010\u0090\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0091\u0001\u001a\u00030\u008c\u00012\u0019\b\u0002\u0010\u0093\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0005\u0012\u00030\u008c\u0001\u0018\u00010\u0092\u0001H\u0007¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0086\u0001\u0010\u0098\u0001\u001a\u00028\u0000\"\u000f\b\u0000\u0010\u008a\u0001*\b0\u0088\u0001j\u0003`\u0089\u0001*\u00020\u00162\u0007\u0010\u008b\u0001\u001a\u00028\u00002\n\b\u0002\u0010\u008d\u0001\u001a\u00030\u008c\u00012\n\b\u0002\u0010\u008e\u0001\u001a\u00030\u008c\u00012\n\b\u0002\u0010\u008f\u0001\u001a\u00030\u008c\u00012\t\b\u0002\u0010\u0090\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0091\u0001\u001a\u00030\u008c\u00012\u0019\b\u0002\u0010\u0093\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0017\u0012\u0005\u0012\u00030\u008c\u0001\u0018\u00010\u0092\u0001H\u0007¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001\u001ay\u0010\u009b\u0001\u001a\u00030\u009a\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\n\b\u0002\u0010\u008d\u0001\u001a\u00030\u008c\u00012\n\b\u0002\u0010\u008e\u0001\u001a\u00030\u008c\u00012\n\b\u0002\u0010\u008f\u0001\u001a\u00030\u008c\u00012\t\b\u0002\u0010\u0090\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0091\u0001\u001a\u00030\u008c\u00012\u0019\b\u0002\u0010\u0093\u0001\u001a\u0012\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u008c\u0001\u0018\u00010\u0092\u0001¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001\u001ak\u0010\u009d\u0001\u001a\u00030\u009a\u0001*\u00020\u00062\n\b\u0002\u0010\u008d\u0001\u001a\u00030\u008c\u00012\n\b\u0002\u0010\u008e\u0001\u001a\u00030\u008c\u00012\n\b\u0002\u0010\u008f\u0001\u001a\u00030\u008c\u00012\t\b\u0002\u0010\u0090\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0091\u0001\u001a\u00030\u008c\u00012\u0019\b\u0002\u0010\u0093\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0005\u0012\u00030\u008c\u0001\u0018\u00010\u0092\u0001¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001\u001ak\u0010\u009f\u0001\u001a\u00030\u009a\u0001*\u00020\u00162\n\b\u0002\u0010\u008d\u0001\u001a\u00030\u008c\u00012\n\b\u0002\u0010\u008e\u0001\u001a\u00030\u008c\u00012\n\b\u0002\u0010\u008f\u0001\u001a\u00030\u008c\u00012\t\b\u0002\u0010\u0090\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0091\u0001\u001a\u00030\u008c\u00012\u0019\b\u0002\u0010\u0093\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0017\u0012\u0005\u0012\u00030\u008c\u0001\u0018\u00010\u0092\u0001¢\u0006\u0006\b\u009f\u0001\u0010 \u0001\u001a'\u0010¡\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000x\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0005\b¡\u0001\u0010{\u001a)\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000¢\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0006\b£\u0001\u0010¤\u0001\u001a\u0013\u0010¥\u0001\u001a\u00020\u000f*\u00020\u000e¢\u0006\u0005\b¥\u0001\u0010\u001d\"'\u0010©\u0001\u001a\u00030¦\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00018F¢\u0006\b\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0019\u0010©\u0001\u001a\u00030¦\u0001*\u00020\u000e8F¢\u0006\b\u001a\u0006\bª\u0001\u0010«\u0001\"&\u0010®\u0001\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00018F¢\u0006\b\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0017\u0010®\u0001\u001a\u00020\u000f*\u00020\u000e8F¢\u0006\u0007\u001a\u0005\b¯\u0001\u0010\u001d\"\u0018\u0010®\u0001\u001a\u00020\u000f*\u00020\u00128F¢\u0006\b\u001a\u0006\b°\u0001\u0010±\u0001\"\u0018\u0010®\u0001\u001a\u00020\u000f*\u00020\u001f8F¢\u0006\b\u001a\u0006\b²\u0001\u0010³\u0001¨\u0006´\u0001"}, d2 = {"T", "", "element", "", "d0", "([Ljava/lang/Object;Ljava/lang/Object;)Z", "", "", "Z", "([BB)Z", "", "", "e0", "([SS)Z", "", "", "b0", "([II)Z", "", "", "c0", "([JJ)Z", "", "", "a0", "([CC)Z", "j0", "([Ljava/lang/Object;)Ljava/lang/Object;", "i0", "([I)I", "l0", "", "", "k0", "([F)Ljava/lang/Float;", "index", "t0", "([Ljava/lang/Object;I)Ljava/lang/Object;", "s0", "([II)Ljava/lang/Integer;", "y0", "([Ljava/lang/Object;Ljava/lang/Object;)I", "u0", "([BB)I", "z0", "([SS)I", "w0", "([II)I", "x0", "([JJ)I", "v0", "([CC)I", "K0", "M0", "L0", "O0", "N0", "T0", "S0", "([C)C", "U0", "n", "", "f0", "([Ljava/lang/Object;I)Ljava/util/List;", "", "g0", "([Ljava/lang/Object;)Ljava/util/List;", "", "C", "destination", "h0", "([Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/Collection;", "a1", "", "V0", "([Ljava/lang/Comparable;)Ljava/util/List;", "W0", "([Ljava/lang/Comparable;)[Ljava/lang/Comparable;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "X0", "([Ljava/lang/Object;Ljava/util/Comparator;)[Ljava/lang/Object;", "Y0", "([Ljava/lang/Object;Ljava/util/Comparator;)Ljava/util/List;", "b1", "i1", "c1", "([B)Ljava/util/List;", "j1", "([S)Ljava/util/List;", "g1", "([I)Ljava/util/List;", "h1", "([J)Ljava/util/List;", "f1", "([F)Ljava/util/List;", "", "", "e1", "([D)Ljava/util/List;", "", "k1", "([Z)Ljava/util/List;", "d1", "([C)Ljava/util/List;", "", "r1", "l1", "s1", "p1", "q1", "o1", "n1", "t1", "m1", "", "u1", "([Ljava/lang/Object;)Ljava/util/Set;", "", "Lkotlin/collections/l0;", "v1", "([Ljava/lang/Object;)Ljava/lang/Iterable;", "P0", "([I)Ljava/lang/Integer;", "Q0", "R0", "([Ljava/lang/Object;)[Ljava/lang/Object;", "R", "other", "Ll30/s;", "y1", "([Ljava/lang/Object;[Ljava/lang/Object;)Ljava/util/List;", "x1", "([Ljava/lang/Object;Ljava/lang/Iterable;)Ljava/util/List;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "A", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "Lkotlin/Function1;", "transform", "C0", "([Ljava/lang/Object;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lz30/l;)Ljava/lang/Appendable;", "A0", "([BLjava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lz30/l;)Ljava/lang/Appendable;", "B0", "([CLjava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lz30/l;)Ljava/lang/Appendable;", "", "G0", "([Ljava/lang/Object;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lz30/l;)Ljava/lang/String;", "E0", "([BLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lz30/l;)Ljava/lang/String;", "F0", "([CLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lz30/l;)Ljava/lang/String;", "X", "Lw60/h;", "Y", "([Ljava/lang/Object;)Lw60/h;", "Z0", "Lf40/g;", "n0", "([Ljava/lang/Object;)Lf40/g;", "indices", "m0", "([I)Lf40/g;", "r0", "([Ljava/lang/Object;)I", "lastIndex", "p0", "q0", "([J)I", "o0", "([F)I", "kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/collections/ArraysKt")
public class s extends q {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterables.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"kotlin/collections/s$a", "", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements Iterable<T>, a40.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object[] f45075a;

        public a(Object[] objArr) {
            this.f45075a = objArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return kotlin.jvm.internal.c.a(this.f45075a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"kotlin/collections/s$b", "Lw60/h;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b<T> implements w60.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object[] f45076a;

        public b(Object[] objArr) {
            this.f45076a = objArr;
        }

        @Override // w60.h
        public Iterator<T> iterator() {
            return kotlin.jvm.internal.c.a(this.f45076a);
        }
    }

    public static final <A extends Appendable> A A0(byte[] bArr, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i11, CharSequence truncated, z30.l<? super Byte, ? extends CharSequence> lVar) throws IOException {
        kotlin.jvm.internal.s.i(bArr, "<this>");
        kotlin.jvm.internal.s.i(buffer, "buffer");
        kotlin.jvm.internal.s.i(separator, "separator");
        kotlin.jvm.internal.s.i(prefix, "prefix");
        kotlin.jvm.internal.s.i(postfix, "postfix");
        kotlin.jvm.internal.s.i(truncated, "truncated");
        buffer.append(prefix);
        int i12 = 0;
        for (byte b11 : bArr) {
            i12++;
            if (i12 > 1) {
                buffer.append(separator);
            }
            if (i11 >= 0 && i12 > i11) {
                break;
            }
            if (lVar != null) {
                buffer.append(lVar.invoke(Byte.valueOf(b11)));
            } else {
                buffer.append(String.valueOf((int) b11));
            }
        }
        if (i11 >= 0 && i12 > i11) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final <A extends Appendable> A B0(char[] cArr, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i11, CharSequence truncated, z30.l<? super Character, ? extends CharSequence> lVar) throws IOException {
        kotlin.jvm.internal.s.i(cArr, "<this>");
        kotlin.jvm.internal.s.i(buffer, "buffer");
        kotlin.jvm.internal.s.i(separator, "separator");
        kotlin.jvm.internal.s.i(prefix, "prefix");
        kotlin.jvm.internal.s.i(postfix, "postfix");
        kotlin.jvm.internal.s.i(truncated, "truncated");
        buffer.append(prefix);
        int i12 = 0;
        for (char c11 : cArr) {
            i12++;
            if (i12 > 1) {
                buffer.append(separator);
            }
            if (i11 >= 0 && i12 > i11) {
                break;
            }
            if (lVar != null) {
                buffer.append(lVar.invoke(Character.valueOf(c11)));
            } else {
                buffer.append(c11);
            }
        }
        if (i11 >= 0 && i12 > i11) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final <T, A extends Appendable> A C0(T[] tArr, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i11, CharSequence truncated, z30.l<? super T, ? extends CharSequence> lVar) throws IOException {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        kotlin.jvm.internal.s.i(buffer, "buffer");
        kotlin.jvm.internal.s.i(separator, "separator");
        kotlin.jvm.internal.s.i(prefix, "prefix");
        kotlin.jvm.internal.s.i(postfix, "postfix");
        kotlin.jvm.internal.s.i(truncated, "truncated");
        buffer.append(prefix);
        int i12 = 0;
        for (T t11 : tArr) {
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

    public static final String E0(byte[] bArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i11, CharSequence truncated, z30.l<? super Byte, ? extends CharSequence> lVar) {
        kotlin.jvm.internal.s.i(bArr, "<this>");
        kotlin.jvm.internal.s.i(separator, "separator");
        kotlin.jvm.internal.s.i(prefix, "prefix");
        kotlin.jvm.internal.s.i(postfix, "postfix");
        kotlin.jvm.internal.s.i(truncated, "truncated");
        return ((StringBuilder) A0(bArr, new StringBuilder(), separator, prefix, postfix, i11, truncated, lVar)).toString();
    }

    public static final String F0(char[] cArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i11, CharSequence truncated, z30.l<? super Character, ? extends CharSequence> lVar) {
        kotlin.jvm.internal.s.i(cArr, "<this>");
        kotlin.jvm.internal.s.i(separator, "separator");
        kotlin.jvm.internal.s.i(prefix, "prefix");
        kotlin.jvm.internal.s.i(postfix, "postfix");
        kotlin.jvm.internal.s.i(truncated, "truncated");
        return ((StringBuilder) B0(cArr, new StringBuilder(), separator, prefix, postfix, i11, truncated, lVar)).toString();
    }

    public static final <T> String G0(T[] tArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i11, CharSequence truncated, z30.l<? super T, ? extends CharSequence> lVar) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        kotlin.jvm.internal.s.i(separator, "separator");
        kotlin.jvm.internal.s.i(prefix, "prefix");
        kotlin.jvm.internal.s.i(postfix, "postfix");
        kotlin.jvm.internal.s.i(truncated, "truncated");
        return ((StringBuilder) C0(tArr, new StringBuilder(), separator, prefix, postfix, i11, truncated, lVar)).toString();
    }

    public static /* synthetic */ String H0(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, z30.l lVar, int i12, Object obj) {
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
        return E0(bArr, charSequence, charSequence2, charSequence3, i11, charSequence5, lVar2);
    }

    public static /* synthetic */ String I0(char[] cArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, z30.l lVar, int i12, Object obj) {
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
        return F0(cArr, charSequence, charSequence2, charSequence3, i11, charSequence5, lVar2);
    }

    public static /* synthetic */ String J0(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, z30.l lVar, int i12, Object obj) {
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
        return G0(objArr, charSequence, charSequence2, charSequence3, i11, charSequence5, lVar2);
    }

    public static <T> T K0(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[r0(tArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final int L0(int[] iArr, int i11) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i12 = length - 1;
                if (i11 == iArr[length]) {
                    return length;
                }
                if (i12 < 0) {
                    break;
                }
                length = i12;
            }
        }
        return -1;
    }

    public static <T> int M0(T[] tArr, T t11) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        if (t11 == null) {
            int length = tArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i11 = length - 1;
                    if (tArr[length] == null) {
                        return length;
                    }
                    if (i11 < 0) {
                        break;
                    }
                    length = i11;
                }
            }
        } else {
            int length2 = tArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i12 = length2 - 1;
                    if (kotlin.jvm.internal.s.e(t11, tArr[length2])) {
                        return length2;
                    }
                    if (i12 < 0) {
                        break;
                    }
                    length2 = i12;
                }
            }
        }
        return -1;
    }

    public static Float N0(float[] fArr) {
        kotlin.jvm.internal.s.i(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[fArr.length - 1]);
    }

    public static <T> T O0(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[tArr.length - 1];
    }

    public static Integer P0(int[] iArr) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        int i11 = iArr[0];
        int iP0 = p0(iArr);
        int i12 = 1;
        if (1 <= iP0) {
            while (true) {
                int i13 = iArr[i12];
                if (i11 < i13) {
                    i11 = i13;
                }
                if (i12 == iP0) {
                    break;
                }
                i12++;
            }
        }
        return Integer.valueOf(i11);
    }

    public static Integer Q0(int[] iArr) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        int i11 = iArr[0];
        int iP0 = p0(iArr);
        int i12 = 1;
        if (1 <= iP0) {
            while (true) {
                int i13 = iArr[i12];
                if (i11 > i13) {
                    i11 = i13;
                }
                if (i12 == iP0) {
                    break;
                }
                i12++;
            }
        }
        return Integer.valueOf(i11);
    }

    public static <T> T[] R0(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        for (T t11 : tArr) {
            if (t11 == null) {
                throw new IllegalArgumentException("null element found in " + tArr + com.modiface.mfecommon.utils.h.f20778d);
            }
        }
        return tArr;
    }

    public static char S0(char[] cArr) {
        kotlin.jvm.internal.s.i(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static <T> T T0(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return tArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static <T> T U0(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    public static <T extends Comparable<? super T>> List<T> V0(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        return q.f(W0(tArr));
    }

    public static final <T extends Comparable<? super T>> T[] W0(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        if (tArr.length == 0) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length);
        kotlin.jvm.internal.s.h(objArrCopyOf, "copyOf(...)");
        T[] tArr2 = (T[]) ((Comparable[]) objArrCopyOf);
        q.O(tArr2);
        return tArr2;
    }

    public static <T> Iterable<T> X(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        return tArr.length == 0 ? w.n() : new a(tArr);
    }

    public static final <T> T[] X0(T[] tArr, Comparator<? super T> comparator) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        kotlin.jvm.internal.s.i(comparator, "comparator");
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length);
        kotlin.jvm.internal.s.h(tArr2, "copyOf(...)");
        q.P(tArr2, comparator);
        return tArr2;
    }

    public static <T> w60.h<T> Y(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        return tArr.length == 0 ? w60.k.i() : new b(tArr);
    }

    public static <T> List<T> Y0(T[] tArr, Comparator<? super T> comparator) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        kotlin.jvm.internal.s.i(comparator, "comparator");
        return q.f(X0(tArr, comparator));
    }

    public static boolean Z(byte[] bArr, byte b11) {
        kotlin.jvm.internal.s.i(bArr, "<this>");
        return u0(bArr, b11) >= 0;
    }

    public static int Z0(int[] iArr) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        int i11 = 0;
        for (int i12 : iArr) {
            i11 += i12;
        }
        return i11;
    }

    public static boolean a0(char[] cArr, char c11) {
        kotlin.jvm.internal.s.i(cArr, "<this>");
        return v0(cArr, c11) >= 0;
    }

    public static final <T> List<T> a1(T[] tArr, int i11) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return w.n();
        }
        int length = tArr.length;
        if (i11 >= length) {
            return i1(tArr);
        }
        if (i11 == 1) {
            return v.e(tArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = length - i11; i12 < length; i12++) {
            arrayList.add(tArr[i12]);
        }
        return arrayList;
    }

    public static boolean b0(int[] iArr, int i11) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        return w0(iArr, i11) >= 0;
    }

    public static final <T, C extends Collection<? super T>> C b1(T[] tArr, C destination) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        kotlin.jvm.internal.s.i(destination, "destination");
        for (T t11 : tArr) {
            destination.add(t11);
        }
        return destination;
    }

    public static boolean c0(long[] jArr, long j11) {
        kotlin.jvm.internal.s.i(jArr, "<this>");
        return x0(jArr, j11) >= 0;
    }

    public static List<Byte> c1(byte[] bArr) {
        kotlin.jvm.internal.s.i(bArr, "<this>");
        int length = bArr.length;
        return length != 0 ? length != 1 ? l1(bArr) : v.e(Byte.valueOf(bArr[0])) : w.n();
    }

    public static <T> boolean d0(T[] tArr, T t11) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        return y0(tArr, t11) >= 0;
    }

    public static List<Character> d1(char[] cArr) {
        kotlin.jvm.internal.s.i(cArr, "<this>");
        int length = cArr.length;
        return length != 0 ? length != 1 ? m1(cArr) : v.e(Character.valueOf(cArr[0])) : w.n();
    }

    public static boolean e0(short[] sArr, short s11) {
        kotlin.jvm.internal.s.i(sArr, "<this>");
        return z0(sArr, s11) >= 0;
    }

    public static List<Double> e1(double[] dArr) {
        kotlin.jvm.internal.s.i(dArr, "<this>");
        int length = dArr.length;
        return length != 0 ? length != 1 ? n1(dArr) : v.e(Double.valueOf(dArr[0])) : w.n();
    }

    public static <T> List<T> f0(T[] tArr, int i11) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        if (i11 >= 0) {
            return a1(tArr, f40.k.f(tArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    public static List<Float> f1(float[] fArr) {
        kotlin.jvm.internal.s.i(fArr, "<this>");
        int length = fArr.length;
        return length != 0 ? length != 1 ? o1(fArr) : v.e(Float.valueOf(fArr[0])) : w.n();
    }

    public static <T> List<T> g0(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        return (List) h0(tArr, new ArrayList());
    }

    public static List<Integer> g1(int[] iArr) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        int length = iArr.length;
        return length != 0 ? length != 1 ? p1(iArr) : v.e(Integer.valueOf(iArr[0])) : w.n();
    }

    public static final <C extends Collection<? super T>, T> C h0(T[] tArr, C destination) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        kotlin.jvm.internal.s.i(destination, "destination");
        for (T t11 : tArr) {
            if (t11 != null) {
                destination.add(t11);
            }
        }
        return destination;
    }

    public static List<Long> h1(long[] jArr) {
        kotlin.jvm.internal.s.i(jArr, "<this>");
        int length = jArr.length;
        return length != 0 ? length != 1 ? q1(jArr) : v.e(Long.valueOf(jArr[0])) : w.n();
    }

    public static int i0(int[] iArr) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        if (iArr.length != 0) {
            return iArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static <T> List<T> i1(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        int length = tArr.length;
        return length != 0 ? length != 1 ? r1(tArr) : v.e(tArr[0]) : w.n();
    }

    public static <T> T j0(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static List<Short> j1(short[] sArr) {
        kotlin.jvm.internal.s.i(sArr, "<this>");
        int length = sArr.length;
        return length != 0 ? length != 1 ? s1(sArr) : v.e(Short.valueOf(sArr[0])) : w.n();
    }

    public static Float k0(float[] fArr) {
        kotlin.jvm.internal.s.i(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[0]);
    }

    public static List<Boolean> k1(boolean[] zArr) {
        kotlin.jvm.internal.s.i(zArr, "<this>");
        int length = zArr.length;
        return length != 0 ? length != 1 ? t1(zArr) : v.e(Boolean.valueOf(zArr[0])) : w.n();
    }

    public static <T> T l0(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[0];
    }

    public static final List<Byte> l1(byte[] bArr) {
        kotlin.jvm.internal.s.i(bArr, "<this>");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b11 : bArr) {
            arrayList.add(Byte.valueOf(b11));
        }
        return arrayList;
    }

    public static f40.g m0(int[] iArr) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        return new f40.g(0, p0(iArr));
    }

    public static final List<Character> m1(char[] cArr) {
        kotlin.jvm.internal.s.i(cArr, "<this>");
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c11 : cArr) {
            arrayList.add(Character.valueOf(c11));
        }
        return arrayList;
    }

    public static <T> f40.g n0(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        return new f40.g(0, r0(tArr));
    }

    public static final List<Double> n1(double[] dArr) {
        kotlin.jvm.internal.s.i(dArr, "<this>");
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d11 : dArr) {
            arrayList.add(Double.valueOf(d11));
        }
        return arrayList;
    }

    public static int o0(float[] fArr) {
        kotlin.jvm.internal.s.i(fArr, "<this>");
        return fArr.length - 1;
    }

    public static final List<Float> o1(float[] fArr) {
        kotlin.jvm.internal.s.i(fArr, "<this>");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f11 : fArr) {
            arrayList.add(Float.valueOf(f11));
        }
        return arrayList;
    }

    public static int p0(int[] iArr) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        return iArr.length - 1;
    }

    public static List<Integer> p1(int[] iArr) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i11 : iArr) {
            arrayList.add(Integer.valueOf(i11));
        }
        return arrayList;
    }

    public static int q0(long[] jArr) {
        kotlin.jvm.internal.s.i(jArr, "<this>");
        return jArr.length - 1;
    }

    public static final List<Long> q1(long[] jArr) {
        kotlin.jvm.internal.s.i(jArr, "<this>");
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j11 : jArr) {
            arrayList.add(Long.valueOf(j11));
        }
        return arrayList;
    }

    public static <T> int r0(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        return tArr.length - 1;
    }

    public static <T> List<T> r1(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        return new ArrayList(w.i(tArr, false, 1, null));
    }

    public static Integer s0(int[] iArr, int i11) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        if (i11 < 0 || i11 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i11]);
    }

    public static final List<Short> s1(short[] sArr) {
        kotlin.jvm.internal.s.i(sArr, "<this>");
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s11 : sArr) {
            arrayList.add(Short.valueOf(s11));
        }
        return arrayList;
    }

    public static <T> T t0(T[] tArr, int i11) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        if (i11 < 0 || i11 >= tArr.length) {
            return null;
        }
        return tArr[i11];
    }

    public static final List<Boolean> t1(boolean[] zArr) {
        kotlin.jvm.internal.s.i(zArr, "<this>");
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z11 : zArr) {
            arrayList.add(Boolean.valueOf(z11));
        }
        return arrayList;
    }

    public static final int u0(byte[] bArr, byte b11) {
        kotlin.jvm.internal.s.i(bArr, "<this>");
        int length = bArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (b11 == bArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    public static <T> Set<T> u1(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        int length = tArr.length;
        return length != 0 ? length != 1 ? (Set) b1(tArr, new LinkedHashSet(t0.e(tArr.length))) : b1.c(tArr[0]) : c1.d();
    }

    public static final int v0(char[] cArr, char c11) {
        kotlin.jvm.internal.s.i(cArr, "<this>");
        int length = cArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (c11 == cArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    public static <T> Iterable<IndexedValue<T>> v1(final T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        return new m0(new z30.a() { // from class: kotlin.collections.r
            @Override // z30.a
            public final Object invoke() {
                return s.w1(tArr);
            }
        });
    }

    public static final int w0(int[] iArr, int i11) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        int length = iArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            if (i11 == iArr[i12]) {
                return i12;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator w1(Object[] objArr) {
        return kotlin.jvm.internal.c.a(objArr);
    }

    public static final int x0(long[] jArr, long j11) {
        kotlin.jvm.internal.s.i(jArr, "<this>");
        int length = jArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (j11 == jArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    public static <T, R> List<l30.s<T, R>> x1(T[] tArr, Iterable<? extends R> other) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        kotlin.jvm.internal.s.i(other, "other");
        int length = tArr.length;
        ArrayList arrayList = new ArrayList(Math.min(x.y(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(l30.z.a(tArr[i11], r11));
            i11++;
        }
        return arrayList;
    }

    public static <T> int y0(T[] tArr, T t11) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        int i11 = 0;
        if (t11 == null) {
            int length = tArr.length;
            while (i11 < length) {
                if (tArr[i11] == null) {
                    return i11;
                }
                i11++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i11 < length2) {
            if (kotlin.jvm.internal.s.e(t11, tArr[i11])) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public static <T, R> List<l30.s<T, R>> y1(T[] tArr, R[] other) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        kotlin.jvm.internal.s.i(other, "other");
        int iMin = Math.min(tArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(l30.z.a(tArr[i11], other[i11]));
        }
        return arrayList;
    }

    public static final int z0(short[] sArr, short s11) {
        kotlin.jvm.internal.s.i(sArr, "<this>");
        int length = sArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (s11 == sArr[i11]) {
                return i11;
            }
        }
        return -1;
    }
}
