#include <stdio.h>
#define TOTAL_SEATS 10
#define FIRST_CLASS 5
#define ECONOMY 10
int main() {
    int seats[TOTAL_SEATS] = {0};

    int section, seat;

    printf("Welcome to the airline's reservation system.\n");

    while (1) {
        printf("\nPlease type 1 for 'first class'\nPlease type 2 for 'economy'\nPlease type 0 to exit\n");
        scanf("%d", &section);

        if (section == 0) {
            printf("Exiting the reservation system. Have a great day!\n");
            break;
        }

        if (section != 1 && section != 2) {
            printf("Invalid selection. Please type 1 or 2.\n");
            continue;
        }

        int startSeat = (section == 1) ? 0 : FIRST_CLASS;
        int endSeat = (section == 1) ? FIRST_CLASS : ECONOMY;

        for (int i = startSeat; i < endSeat; i++) {
            if (seats[i] == 0) {
                seats[i] = 1; // Seat is assigned
                seat = i + 1;
                printf("Seat number %d assigned in the %s section.\n", seat, (section == 1) ? "first class" : "economy");
                break;
            }

            if (i == endSeat - 1) {
                printf("All seats in the %s section are full.\n", (section == 1) ? "first class" : "economy");
                printf("Would you like to be placed in the other section? (1 for yes, 0 for no): ");
                int choice;
                scanf("%d", &choice);

                if (choice == 1) {
                    section = (section == 1) ? 2 : 1;
                    startSeat = (section == 1) ? 0 : FIRST_CLASS;
                    endSeat = (section == 1) ? FIRST_CLASS : ECONOMY;
                    i = startSeat - 1; // Reset loop to check the new section
                } else {
                    printf("Next flight leaves in 3 hours.\n");
                    break;
                }
            }
        }
    }

    return 0;
}
