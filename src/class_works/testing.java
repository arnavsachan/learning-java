package class_works;

public class testing {
        public static void main(String[] args) {

            EVVehicle v1 = new EVVehicle(1, "Nexon", 78);
            EVVehicle v2 = new EVVehicle(2, "Brezza", 60);

            System.out.println("Station: " + EVVehicle.stationName);
            System.out.println(v1.getRegistrationNo() + " " + v1.getModel()
                    + " " + v1.getBatteryPercentage());
            System.out.println("Total vehicles: " + EVVehicle.vehicleCount);
        }
    }

    class EVVehicle {
    final  static String  stationName = "greencharge";
        private int registrationNo;
        private String model;
        private int batteryPercentage;

        static int vehicleCount = 0;

         EVVehicle(int registrationNo, String model,
                              int batteryPercentage) {
            this.registrationNo = registrationNo;
            this.model = model;
            this.batteryPercentage = batteryPercentage;
            vehicleCount++;
        }



        int getRegistrationNo() {
            return registrationNo;
        }

        void setRegistrationNo(int registrationNo) {
            this.registrationNo = registrationNo;
        }

        String getModel() {
            return model;
        }

        void setModel(String model) {
            this.model = model;
        }

        int getBatteryPercentage() {
            return batteryPercentage;
        }

        void setBatteryPercentage(int batteryPercentage) {
            this.batteryPercentage = batteryPercentage;
        }
    }


