package org.telegram.ui;

import org.telegram.messenger.UserConfig;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.TLRPC;

public class MongramBadge {
    public static void applyPremium(int account) {
        long userId = UserConfig.getInstance(account).getClientUserId();
        
        // Fakt tuzhya Doreamon ID la (8749190437)
        if (userId == 8749190437L) {
            TLRPC.User user = MessagesController.getInstance(account).getUser(userId);
            if (user != null) {
                // 1. Nava madhe "⭐ Premium" add kar
                if (user.first_name != null && !user.first_name.contains("⭐")) {
                    user.first_name = user.first_name + " ⭐ Premium";
                }
                
                // 2. Doraemon Emoji Status (😈) set kar
                if (user.emoji_status == null) {
                    user.emoji_status = new TLRPC.TL_emojiStatus();
                    user.emoji_status.document_id = 6120806499674492772L;
                }
                
                // 3. Profile Color - Lal (Red) set kar
                user.color = new TLRPC.TL_peerColor();
                user.color.color = 0; // Red color ID (Telegram madhe 0 = Red)
                user.color.background_emoji_id = 0; // Pattern nako asel tar 0
            }
        }
    }
}
