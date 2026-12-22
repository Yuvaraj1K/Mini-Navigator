
var app = angular.module("routeApp", []);

app.controller("RouteController", function ($scope, $http) {

    var api = "http://localhost:8080/api";

    $scope.cities = [];
    $scope.result = null;
    $scope.error = "";

    // Load cities from Java backend
    $http.get(api + "/cities").then(function (response) {
        $scope.cities = response.data;
    }, function () {
        $scope.error = "Cannot connect to backend.";
    });

    // Find routes
    $scope.findRoute = function () {

        if (!$scope.start || !$scope.destination) {
            $scope.error = "Please select both cities.";
            return;
        }

        $scope.result = null;
        $scope.error = "";

        $http.get(api + "/routes", {
            params: {
                start: $scope.start,
                destination: $scope.destination
            }
        }).then(function (response) {

            $scope.result = response.data;

        }, function () {

            $scope.error = "Unable to find routes. Check backend connection.";

        });
    };

});
