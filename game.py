import pygame, sys, random

pygame.init()

# Screen setup
W, H = 600, 400
win = pygame.display.set_mode((W, H))
pygame.display.set_caption("Mini Max Payne Lite")

# Colors
WHITE = (255, 255, 255)
RED = (200, 50, 50)
BLACK = (0, 0, 0)
BLUE = (0, 0, 255)
YELLOW = (255, 255, 0)

# Player setup
player = pygame.Rect(W // 2 - 25, H - 60, 50, 30)
bullets = []
enemies = []

score = 0
health = 3

font = pygame.font.SysFont("Arial", 24)
clock = pygame.time.Clock()

# Game states: START, PLAYING, GAMEOVER
game_state = "START"


def draw_text(text, x, y, center=False):
    surf = font.render(text, True, WHITE)
    rect = surf.get_rect(center=(x, y)) if center else (x, y)
    if center:
        win.blit(surf, rect)
    else:
        win.blit(surf, (x, y))


# Game loop
while True:
    win.fill(BLACK)

    # Handle events
    for e in pygame.event.get():
        if e.type == pygame.QUIT:
            pygame.quit()
            sys.exit()

        if game_state == "START":
            if e.type == pygame.KEYDOWN and e.key == pygame.K_RETURN:
                game_state = "PLAYING"
                score, health, bullets, enemies = 0, 3, [], []

        elif game_state == "PLAYING":
            if e.type == pygame.KEYDOWN and e.key == pygame.K_SPACE:
                bullets.append(pygame.Rect(player.centerx - 3, player.top - 10, 6, 10))

        elif game_state == "GAMEOVER":
            if e.type == pygame.KEYDOWN and e.key == pygame.K_RETURN:
                game_state = "PLAYING"
                score, health, bullets, enemies = 0, 3, [], []

    keys = pygame.key.get_pressed()

    # -------------------- PLAYING LOGIC --------------------
    if game_state == "PLAYING":
        # Player movement
        if keys[pygame.K_LEFT] and player.left > 0:
            player.move_ip(-5, 0)
        if keys[pygame.K_RIGHT] and player.right < W:
            player.move_ip(5, 0)

        # Update bullets
        for b in bullets[:]:
            b.move_ip(0, -7)
            if b.bottom < 0:
                bullets.remove(b)

        # Spawn enemies randomly
        if random.randint(1, 40) == 1:
            enemies.append(pygame.Rect(random.randint(0, W - 40), 0, 40, 30))

        # Update enemies
        for en in enemies[:]:
            en.move_ip(0, 3)
            if en.colliderect(player):
                enemies.remove(en)
                health -= 1
            elif en.top > H:
                enemies.remove(en)

        # Bullet-enemy collisions
        for en in enemies[:]:
            for b in bullets[:]:
                if en.colliderect(b):
                    bullets.remove(b)
                    enemies.remove(en)
                    score += 10
                    break

        # Check game over
        if health <= 0:
            game_state = "GAMEOVER"

        # Draw everything
        pygame.draw.rect(win, BLUE, player)
        for b in bullets:
            pygame.draw.rect(win, YELLOW, b)
        for en in enemies:
            pygame.draw.rect(win, RED, en)

        draw_text(f"Score: {score}", 10, 10)
        draw_text(f"Lives: {health}", W - 100, 10)

    # -------------------- START SCREEN --------------------
    elif game_state == "START":
        draw_text("MINI MAX PAYNE", W // 2, H // 3, center=True)
        draw_text("Move: ← →   Shoot: SPACE", W // 2, H // 2, center=True)
        draw_text("Press ENTER to Start", W // 2, H // 2 + 50, center=True)

    # -------------------- GAME OVER SCREEN --------------------
    elif game_state == "GAMEOVER":
        draw_text("GAME OVER", W // 2, H // 3, center=True)
        draw_text(f"Score: {score}", W // 2, H // 2, center=True)
        draw_text("Press ENTER to Restart", W // 2, H // 2 + 50, center=True)

    # Refresh the screen
    pygame.display.flip()
    clock.tick(60)
    
    
    """command to download libraries
    
    sudo apt update
    sudo apt install python3-pygame"""
    
